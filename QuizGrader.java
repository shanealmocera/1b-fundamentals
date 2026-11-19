public class QuizGrader { // ito yung pangalan ng class na QuizGrader
    public static void main(String[] args) { // dito nagsisimula magrun yung program

        char[] answerKey = {'A', 'C', 'B', 'D', 'A', 'C', 'C', 'B', 'A', 'D'}; // gumawa ng char array para sa tamang sagot (answer key)

        char[] studentAnswers = {'A', 'B', 'B', 'D', 'C', 'C', 'C', 'B', 'A', 'A'}; // gumawa ng char array para sa mga sagot ng student

        int correctCount = 0;  // ito yung variable na magbibilang ng tamang sagot na nagsisimula sa 0

        for (int i = 0; i < answerKey.length; i++) { // loop mula index 0 gang bago umabot sa haba ng array (10 items)

            if (studentAnswers[i] == answerKey[i]) { // tinitingnan kung pareho ang sagot ng studnet at yung answer key sa index na 'i'

                correctCount++; // kapag pareho, dagdagan ng 1 yung correctCount
            }
        } // dito nagtatapos ang for loop

        double scorePercentage = ((double) correctCount / answerKey.length) * 100; // kinukwenta yung percentage tas ginawang double yung correctCount para hindi mag-integer division

        System.out.println("Correct Answers: " + correctCount + "/" + answerKey.length); // dito pinapakita yung bilang ng tamang sagot mula sa kabuuang tanong

        System.out.println("Score Percentage: " + scorePercentage + "%"); // tapos pinapakita dito yung final percentage

        if (scorePercentage >= 70.0) { // kung 70.0 pataas ang score, pasado
            System.out.println("Result: PASS"); // pinapakita kung pasado
        } else { // kung mas mababa sa 70.0
            System.out.println("Result: FAIL"); // pinapakita kung bagsak
        }
    }
} // Dito nagtatapos yng class
