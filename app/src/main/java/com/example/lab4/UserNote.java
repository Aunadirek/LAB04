package com.example.lab4;

public class UserNote {
    private User user;
    private Note note;

    public void setUser(User user) {
        this.user = user;
    }

    public void setNote(Note note) {
        this.note = note;
    }

    public void showNote() {
        System.out.println("=== User's Note Info ===");
        if (user != null && note != null) {
            System.out.println("Owner: " + user.getUsername());
            note.getSummary();
        } else {
            System.out.println("No user or note assigned.");
        }
    }
}