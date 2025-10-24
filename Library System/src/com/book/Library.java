package com.book;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println(" Book added successfully!");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println(" User registered successfully!");
    }

    public void showAvailableBooks() {
        System.out.println("\n Available Books:");
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println(book.getBookId() + " - " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    public void issueBook(int bookId, int userId) {
        Book foundBook = null;
        User foundUser = null;

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                foundBook = book;
                break;
            }
        }

        for (User user : users) {
            if (user.getUserId() == userId) {
                foundUser = user;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println(" Book not found!");
            return;
        }

        if (foundBook.isIssued()) {
            System.out.println(" Book is already issued!");
            return;
        }

        if (foundUser == null) {
            System.out.println(" User not found!");
            return;
        }

        foundBook.setIssued(true);
        foundUser.setIssuedBookId(bookId);
        System.out.println(" Book issued successfully to " + foundUser.getName());
    }

    public void returnBook(int userId) {
        User foundUser = null;

        for (User user : users) {
            if (user.getUserId() == userId) {
                foundUser = user;
                break;
            }
        }

        if (foundUser == null) {
            System.out.println(" User not found!");
            return;
        }

        int bookId = foundUser.getIssuedBookId();
        if (bookId == -1) {
            System.out.println(" This user has not issued any book!");
            return;
        }

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                book.setIssued(false);
                break;
            }
        }

        foundUser.setIssuedBookId(-1);
        System.out.println(" Book returned successfully!");
    }

    public void showBookSummary() {
        int totalBooks = books.size();
        int issuedBooks = 0;

        for (Book book : books) {
            if (book.isIssued()) {
                issuedBooks++;
            }
        }

        int availableBooks = totalBooks - issuedBooks;

        System.out.println("\n📊 Library Summary:");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Issued Books: " + issuedBooks);
        System.out.println("Available Books: " + availableBooks);
    }

}
