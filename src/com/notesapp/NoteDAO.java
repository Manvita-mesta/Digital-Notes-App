package com.notesapp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    // ➕ Add Note
    public void addNote(Note note) {
        String query = "INSERT INTO notes (title, content) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, note.getTitle());
            ps.setString(2, note.getContent());
            ps.executeUpdate();

            System.out.println("✅ Note added successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error adding note!");
            e.printStackTrace();
        }
    }

    // 📖 View All Notes
    public List<Note> getAllNotes() {
        List<Note> notesList = new ArrayList<>();
        String query = "SELECT * FROM notes ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Note note = new Note(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getString("created_at")
                );
                notesList.add(note);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching notes!");
            e.printStackTrace();
        }
        return notesList;
    }

    // ✏️ Update Note
    public void updateNote(int id, String newTitle, String newContent) {
        String query = "UPDATE notes SET title = ?, content = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, newTitle);
            ps.setString(2, newContent);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Note updated successfully!");
            } else {
                System.out.println("⚠️ No note found with that ID!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error updating note!");
            e.printStackTrace();
        }
    }

    // ❌ Delete Note
    public void deleteNote(int id) {
        String query = "DELETE FROM notes WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Note deleted successfully!");
            } else {
                System.out.println("⚠️ No note found with that ID!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error deleting note!");
            e.printStackTrace();
        }
    }
}
