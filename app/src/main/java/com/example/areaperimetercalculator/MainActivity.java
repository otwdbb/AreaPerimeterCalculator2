package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {
    EditText et_j_length;
    EditText et_j_width;
    ConstraintLayout cons_j_squareRectView;
    Spinner sp_J_shapes;
    TextView tv_j_areaPerimeter;
    ArrayAdapter<String> spinnerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_length = findViewById(R.id.et_v_length);
        et_j_width = findViewById(R.id.et_v_width);
        cons_j_squareRectView = findViewById(R.id.cont_v_squareRectangle);
        sp_J_shapes = findViewById(R.id.sp_v_selectShape);
        tv_j_areaPerimeter =findViewById(R.id.tv_v_computedValues);

        //because we are making a simple drop down menu(spinner that will only contains
        //strings as options. We can use string array with built in array adaptor
        //to populate answer

        //we will use this to populate our spinner

        String[] shapes = new String[]{"Square, ","Rectangle", "Circle", "Triangle"};

        //adapter is what links the java with the xml for the spinner

        spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,shapes);

        sp_J_shapes.setAdapter(spinnerAdapter);

        setupSpinnerChangeListener();
        textChangeListenerSquareRect();
    }

    public void setupSpinnerChangeListener()
    {
        sp_J_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0)
                {
                    //square
                    cons_j_squareRectView.setVisibility(View.VISIBLE);


                }
                else if(position == 1)
                {
                    //rect
                    cons_j_squareRectView.setVisibility(View.VISIBLE);

                }
                else if(position == 2)
                {
                    //circle
                    hideConstraintView(cons_j_squareRectView);
                }
                else if(position == 3)
                {

                    //tri
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });






    }


    public void hideConstraintView(ConstraintLayout cl)
    {
        cl.setVisibility(View.INVISIBLE);
    }

    public void textChangeListenerSquareRect()
    {
        et_j_width.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                    setAreaAndPerimeterSquareRect(et_j_length.getText().toString(), et_j_width.getText().toString());
            }
        });
    }
    public void setAreaAndPerimeterSquareRect(String lengthS,String widthS)
    {
        if(lengthS.isEmpty()||widthS.isEmpty())
        {
            return;
        }
        double length = Integer.parseInt(lengthS);
        double width = Integer.parseInt(widthS);

        double area = length * width;
        double perimeter = length + length + width + width;
        tv_j_areaPerimeter.setText("Area ="+ area + "\nPerimeter = "+ perimeter);










    }





}
