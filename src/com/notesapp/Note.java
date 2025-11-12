package com.notesapp;

public class Note {
    private int id;
    private String title;
    private String content;
    private String createdAt;

    // 🧱 Constructor (for inserting a new note)
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // 🧱 Constructor (for reading notes from DB)
    public Note(int id, String title, String content, String createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    // 🧠 Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "\n📝 Note ID: " + id +
               "\n📌 Title: " + title +
               "\n🗒️ Content: " + content +
               "\n⏰ Created At: " + createdAt + "\n";
    }
}
