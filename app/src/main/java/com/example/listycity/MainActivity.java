package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> dataList;
    private ArrayAdapter<String> cityAdapter;
    private ListView cityList;
    private int selectedCityPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        Button addCityButton = findViewById(R.id.add_city_button);
        Button deleteCityButton = findViewById(R.id.delete_city_button);
        LinearLayout addCityLayout = findViewById(R.id.add_city_layout);
        EditText newCityEditText = findViewById(R.id.new_city_editText);
        Button confirmButton = findViewById(R.id.confirm_button);

        String[] cities = {"Karachi, Lahore, Nowshera"};
        dataList = new ArrayList<>(Arrays.asList(cities));
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, R.id.content_view, dataList);
        cityList.setAdapter(cityAdapter);

        addCityButton.setOnClickListener(v -> addCityLayout.setVisibility(View.VISIBLE));

        confirmButton.setOnClickListener(v -> {
            String newCity = newCityEditText.getText().toString();
            if (!newCity.isEmpty()) {
                dataList.add(newCity);
                cityAdapter.notifyDataSetChanged();
                newCityEditText.setText("");
                addCityLayout.setVisibility(View.GONE);
            }
        });

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedCityPosition = position;
            // Highlight the selected item
            view.setSelected(true);
        });

        deleteCityButton.setOnClickListener(v -> {
            if (selectedCityPosition != -1) {
                dataList.remove(selectedCityPosition);
                cityAdapter.notifyDataSetChanged();
                selectedCityPosition = -1; // Reset selection
            }
        });
    }
}
