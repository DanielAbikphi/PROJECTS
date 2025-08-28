package MyGUIProjects;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


public class Calculator_GUI extends Application
{
    //This is a calculator GUI that will involve the use of gridpane, different buttons and another pane for the display of buttons pressed
    //The grid pane  will be put into a root pane
    public static void main(String[] args) {
        launch(args);
    }

    //making an accessible variable 
    TextField inField;

    @Override
    @SuppressWarnings("unused")
    public void start(Stage primaryStage) throws Exception 
    {
        //we will need a BorderPane, FlowPane and a GridPane
        BorderPane root = new BorderPane(); //the border pane will help us layout where the other panes would be at
        FlowPane inBox = new FlowPane(); //the flow pane will help us for displaying the input based on the buttons we press
        GridPane butGrid = new GridPane(); //this will help us determine the layout of each button

        //making the textfield for the input
        inField = new TextField();
        inField.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        inField.setPrefWidth(340);
        inField.setPrefHeight(60);
        inField.setAlignment(Pos.CENTER_RIGHT); //this makes us get our input from the right

        //when using setStyle can group multiple changes using a semicolon
        inField.setStyle("-fx-background-color: black;-fx-text-fill: white"); 

        //addint the textfield to the flow pane
        inBox.getChildren().add(inField);


        //BUTTONS FOR ALL THE NUMBERS
        //0
        Button but0 = new Button("0");
        but0.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but0.setPrefWidth(80);
        but0.setStyle("-fx-background-color: grey;-fx-text-fill: white"); 
        but0.setOnAction(event-> //when button is pressed , it will add the number to the text field
        {
            inField.setText(inField.getText() + "0");
        });

        //1
        Button but1 = new Button("1");
        but1.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but1.setPrefWidth(80);
        but1.setStyle("-fx-background-color: grey;-fx-text-fill: white"); 
        but1.setOnAction(event->
        {
            inField.setText(inField.getText() + "1");
        });

        //2
        Button but2 = new Button("2");
        but2.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but2.setPrefWidth(80);
        but2.setStyle("-fx-background-color: grey;-fx-text-fill: white"); 
        but2.setOnAction(event-> 
        {
            inField.setText(inField.getText() + "2");
        });

        //3
        Button but3 = new Button("3");
        but3.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but3.setPrefWidth(80);
        but3.setStyle("-fx-background-color: grey;-fx-text-fill: white"); 
        but3.setOnAction(event->
        {
            inField.setText(inField.getText() + "3");
        });

        //4
        Button but4 = new Button("4");
        but4.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but4.setPrefWidth(80);
        but4.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but4.setOnAction(event->
        {
            inField.setText(inField.getText() + "4");
        });

        //5
        Button but5 = new Button("5");
        but5.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but5.setPrefWidth(80);
        but5.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but5.setOnAction(event->
        {
            inField.setText(inField.getText() + "5");
        });

        //6
        Button but6 = new Button("6");
        but6.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but6.setPrefWidth(80);
        but6.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but6.setOnAction(event->
        {
            inField.setText(inField.getText() + "6");
        });

        //7
        Button but7 = new Button("7");
        but7.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but7.setPrefWidth(80);
        but7.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but7.setOnAction(event->
        {
            inField.setText(inField.getText() + "7");
        });

        //8
        Button but8 = new Button("8");
        but8.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but8.setPrefWidth(80);
        but8.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but8.setOnAction(event->
        {
            inField.setText(inField.getText() + "8");
        });
        
        
        //9
        Button but9 = new Button("9");
        but9.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        but9.setPrefWidth(80);
        but9.setStyle("-fx-background-color: grey;-fx-text-fill: white");
        but9.setOnAction(event->
        {
            inField.setText(inField.getText() + "9");
        });

        //making the button for the basic math operations
        //add
        Button butAdd = new Button("+");
        butAdd.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butAdd.setPrefWidth(80);
        butAdd.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butAdd.setOnAction(event->
        {
            inField.setText(inField.getText() + "+");
        });

        //sub
        Button butSub = new Button("-");
        butSub.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butSub.setPrefWidth(80);
        butSub.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butSub.setOnAction(event->
        {
            inField.setText(inField.getText() + "-");
            
        });

        //division
        Button butDiv = new Button("/");
        butDiv.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butDiv.setPrefWidth(80);
        butDiv.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butDiv.setOnAction(event->
        {
            inField.setText(inField.getText() + "/");
        });

        //multiply
        Button butMul = new Button("*");
        butMul.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butMul.setPrefWidth(80);
        butMul.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butMul.setOnAction(event->
        {
            inField.setText(inField.getText() + "*");
        });

        //equals button
        Button butEquals = new Button("=");
        butEquals.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butEquals.setPrefWidth(80);
        butEquals.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butEquals.setOnAction(event->
        {
            //FIGURE OUT HOW TO  GET THE TEXT FROM THE TEXT FIELD AND PERFORM THE CALCULATION

            //first lets get the input from the textfield
            String input = inField.getText();

            //then we want to split the input after checking if there are any operators
            if(input.contains("+"))
            {
                //split the input into two parts with the operator in between in a string array
                String[] adds = input.split("\\+");
                //now we parse each part of the array as a float and add them to each other
                Float result = Float.parseFloat(adds[0]) + Float.parseFloat(adds[1]);
                // now we set the textField to the result
                inField.setText(result.toString());
            }
            else if(input.contains("-"))
            {
                //split the input into two parts with the operator in between in a string array
                String[] adds = input.split("\\-");
                //now we parse each part of the array as a float and subtract them to each other
                Float result = Float.parseFloat(adds[0]) - Float.parseFloat(adds[1]);
                // now we set the textField to the result(after it is converted back to a string)
                inField.setText(result.toString());
            }
            else if(input.contains("/"))
            {
                //split the input into two parts with the operator in between in a string array
                String[] adds = input.split("\\/");
                //now we parse each part of the array as a float and divide them to each other
                Float result = Float.parseFloat(adds[0]) / Float.parseFloat(adds[1]);
                // now we set the textField to the result
                inField.setText(result.toString());
            }
            else if(input.contains("*"))
            {
                //split the input into two parts with the operator in between in a string array
                String[] adds = input.split("\\*");
                //now we parse each part of the array as a float and multiply them to each other
                Float result = Float.parseFloat(adds[0]) * Float.parseFloat(adds[1]);
                // now we set the textField to the result
                inField.setText(result.toString());
            }
            else if (input.contains("\u03C0"))
            {
                String[] adds = input.split("\\\u03C0");
                Float result = (float) (Float.parseFloat(adds[0]) * Math.PI);
                inField.setText(result.toString());
                // Float num = 1.0f;
                // if (adds[0].isEmpty())
                // {
                //     num = Float.parseFloat(adds[0]);
                // }
                // if (adds[0].contains("-"))
                // {
                //     Float result = (float)(num - Math.PI);
                //     inField.setText(result.toString());

                // }
                // else 
                // {
                //     Float result = (float) (Float.parseFloat(adds[0]) * Math.PI);
                //     inField.setText(result.toString());
                // }
            }
            else
            {
                inField.setText(inField.getText());
            }


        });

        //delete button
        Button butDelete = new Button("DEL");
        butDelete.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butDelete.setPrefWidth(80);
        butDelete.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butDelete.setOnAction(event->
        {
            String currentText = inField.getText();
            if (!currentText.isEmpty()) {
                inField.setText(currentText.substring(0, currentText.length() - 1));
            }
            else{
                inField.setText("");
            }
            // inField.setText("");
            //this gets the text from the textField and then returns a new string using the  substring method
            //starting from index 0 and to the end of the  string,excluding the last index which effectively removing the last character
        });

        //Pi  button
        Button butPi = new Button("\u03C0");
        butPi.setFont(Font.font("Lobster",FontWeight.EXTRA_BOLD, 20));
        butPi.setPrefWidth(80);
        butPi.setStyle("-fx-background-color: orange;-fx-text-fill: white");
        butPi.setOnAction(event->
        {
            //this will set the text on the textfield as pi
            inField.setText(inField.getText() + "\u03C0");
        });
        



        //adding each button to the grid pane
        butGrid.add(but1,0,0);
        butGrid.add(but2,1,0);
        butGrid.add(but3,2,0);
        butGrid.add(but4,0,1);
        butGrid.add(but5,1,1);
        butGrid.add(but6,2,1);
        butGrid.add(but7,0,2);
        butGrid.add(but8,1,2);
        butGrid.add(but9,2,2);
        butGrid.add(but0,0,3);
        butGrid.add(butAdd,1,3);
        butGrid.add(butSub,2,3);
        butGrid.add(butDiv,3,1);
        butGrid.add(butMul,3,2);
        butGrid.add(butEquals,3,3);
        butGrid.add(butDelete,3,0);
        butGrid.add(butPi,4,0);

        //lets also set some spacing between the buttons 
        butGrid.setPrefWidth(50);
        butGrid.setHgap(5);
        butGrid.setVgap(5);
        //butGrid.setAlignment(Pos.CENTER);
        butGrid.setStyle("-fx-background-color: black");

        //adding the other panes to the gridpane
        root.setTop(inBox);
        root.setCenter(butGrid);
        //making the scene
        Scene scene = new Scene(root,337,235);
        
        primaryStage.setTitle("CALCULATOR");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    
}

//THIS IS ANOTHER WAY TO DO THE MATHEMATICAL FUNCTION OF A CALCULATOR
            //String input = inField.getText();

            // try {
            //     // Check for the operator and split the input accordingly
            //     if (input.contains("+")) {
            //         String[] operands = input.split("\\+");
            //         double result = Double.parseDouble(operands[0]) + Double.parseDouble(operands[1]);
            //         inField.setText(String.valueOf(result));
            //     } else if (input.contains("-")) {
            //         String[] operands = input.split("-");
            //         double result = Double.parseDouble(operands[0]) - Double.parseDouble(operands[1]);
            //         inField.setText(String.valueOf(result));
            //     } else if (input.contains("*")) {
            //         String[] operands = input.split("\\*");
            //         double result = Double.parseDouble(operands[0]) * Double.parseDouble(operands[1]);
            //         inField.setText(String.valueOf(result));
            //     } else if (input.contains("/")) {
            //         String[] operands = input.split("/");
            //         double result = Double.parseDouble(operands[0]) / Double.parseDouble(operands[1]);
            //         inField.setText(String.valueOf(result));
            //     }
            // } catch (Exception e) {
            //     inField.setText("Error");
            // }