# ♟️ Chess Board Project (Java + HTML/CSS)

A beginner-friendly Chess project that demonstrates how Java can generate a frontend UI using HTML and CSS — without using JavaScript or APIs.

---

## 🚀 Project Overview

This project simulates a chessboard where:

- Java handles the game logic and board state  
- HTML & CSS handle the visual representation  
- The board updates dynamically by regenerating the HTML file from Java  

This approach shows how backend logic can control UI without using APIs or JavaScript.

---

## 📁 Project Structure

ChessProject/
├── Main.java        # Core Java logic (game + HTML generator)  
├── Chess.class      # Compiled Java class  
├── Main.class       # Compiled Java class  
├── index.html       # Auto-generated chess board UI  
└── style.css        # Styling for the chessboard  

---

## ⚙️ How It Works

1. Java initializes the chessboard using a 2D array  
2. It generates index.html dynamically  
3. Each move updates the board state  
4. Java rewrites the HTML file  
5. User refreshes browser to see updated board  

---

## ▶️ How to Run

1. Compile Java Code  
   javac Main.java  

2. Run the Program  
   java Main  

3. Open UI  
   Open index.html in your browser  
   Refresh after every move  

---

## 🎮 How to Play

Enter moves in the console:

x1 y1 x2 y2  

Example:

6 0 5 0  

This moves a pawn forward.

---

## 🧠 Concepts Used

- Object-Oriented Programming (OOP)  
- 2D Arrays  
- File Handling in Java  
- HTML & CSS Grid Layout  
- Separation of Concerns (Logic vs UI)  

---

## ⚠️ Limitations

- No move validation (any piece can move anywhere)  
- No real-time interaction  
- Manual browser refresh required  
- No check/checkmate logic  

---

## 🎯 Learning Outcome

This project helps in understanding:

- How backend logic can generate frontend UI  
- Basics of integrating different technologies  
- File-based communication between systems  

---

## 💡 Future Improvements

- Add move validation logic  
- Implement full chess rules  
- Convert into a real-time web app using APIs  
- Add interactive UI with JavaScript  

---

## 👨‍💻 Author

Daniya Yadav  

---

## ⭐ Support

If you like this project, give it a star on GitHub and feel free to fork and improve it!
