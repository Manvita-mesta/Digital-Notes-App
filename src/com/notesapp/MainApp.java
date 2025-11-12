package com.notesapp;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static final Scanner sc = new Scanner(System.in);
    private static final NoteDAO noteDAO = new NoteDAO();

    public static void main(String[] args) {

        System.out.println("=== 🗒️ Welcome to Digital Notes App ===");

        while (true) {
            System.out.println("\n1️⃣ Add Note");
            System.out.println("2️⃣ View All Notes");
            System.out.println("3️⃣ Update Note");
            System.out.println("4️⃣ Delete Note");
            System.out.println("5️⃣ Exit");
            System.out.print("👉 Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input, try again!");
                continue;
            }

            switch (choice) {
                case 1 -> addNote();
                case 2 -> viewNotes();
                case 3 -> updateNote();
                case 4 -> deleteNote();
                case 5 -> exitApp();
                default -> System.out.println("⚠️ Invalid choice, please try again!");
            }
        }
    }

    private static void addNote() {
        System.out.print("\n📌 Enter title: ");
        String title = sc.nextLine();
        System.out.print("🗒️ Enter content: ");
        String content = sc.nextLine();

        Note note = new Note(title, content);
        noteDAO.addNote(note);
    }

    private static void viewNotes() {
        System.out.println("\n📚 All Notes:");
        List<Note> notes = noteDAO.getAllNotes();
        if (notes.isEmpty()) {
            System.out.println("😶 No notes found!");
        } else {
            notes.forEach(System.out::println);
        }
    }

    private static void updateNote() {
        System.out.print("\n✏️ Enter Note ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("📌 New title: ");
        String newTitle = sc.nextLine();
        System.out.print("🗒️ New content: ");
        String newContent = sc.nextLine();

        noteDAO.updateNote(id, newTitle, newContent);
    }

    private static void deleteNote() {
        System.out.print("\n🗑️ Enter Note ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        noteDAO.deleteNote(id);
    }

    private static void exitApp() {
        System.out.println("\n👋 Exiting Digital Notes App... Byeee!");
        sc.close();
        System.exit(0);
    }
}
