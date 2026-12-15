
# Petri Lab - OOP Assignment 1

## 1. About the Project

This project simulates the growth of microbes in a Petri dish.

Each microbe has energy, size, species and generation.
Microbes can eat food, lose energy, divide and die.
The PetriDish class manages microbes using an array.

## 2. How to Run

Compile the project:

javac -d out src/*.java

Run the simulation:

java -cp out Main

Run tests:

java -cp out PetriTests

## 3. Screenshots

Add screenshots of:
- Main program output.
- PetriTests with all tests passing.

## 4. OOP Questions

### Why are there no setters for species, energy and generation?

Species is final because a microbe cannot change its species.
Energy changes only through methods such as eat(), live() and divide().
Generation changes only when a new daughter is created.

### Why does tick() save the original count?

The original count prevents newly created daughter microbes
from living or dividing during the same tick.
They should participate starting from the next tick.

### One bug and how I fixed it

One possible bug was incorrect array management when removing
dead microbes. I fixed it by moving living microbes to the
left and setting the remaining cells to null.

## 5. AI Usage

AI tool: ChatGPT.

I used AI to understand Java OOP concepts,help develop and explain the code.


