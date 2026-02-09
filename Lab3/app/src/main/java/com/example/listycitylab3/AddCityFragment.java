package com.example.listycitylab3;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {
    interface AddCityDialogListener {
        void addCity(City city);
        void updateCity();
    }

    private AddCityDialogListener listener;
    public static AddCityFragment newInstance(City city) {
        Bundle args = new Bundle();
        args.putSerializable("city", city);

        AddCityFragment fragment = new AddCityFragment();
        fragment.setArguments(args);
        return fragment;
    }


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof AddCityDialogListener) {
            listener = (AddCityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement AddCityDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        City city = null;
//        final City cityToEdit = city;
        Bundle args = getArguments();
        if (args != null) {
            city = (City) args.getSerializable("city");
        }
        final City cityToEdit = city;
        View view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_add_city, null);
        EditText editCityName = view.findViewById(R.id.edit_text_city_text);
        EditText editProvinceName = view.findViewById(R.id.edit_text_province_text);
        boolean isEdited = (city != null);
        if (isEdited) {
            editCityName.setText(city.getName());
            editProvinceName.setText(city.getProvince());
        }
        String title = isEdited ? "Edit city" : "Add a city";
        String positiveText = isEdited ? "Save" : "Add";

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        return builder
                .setView(view)
                .setTitle(title)
                .setNegativeButton("Cancel", null)
                .setPositiveButton(positiveText, (dialog, which) -> {
                    String cityName= editCityName.getText().toString();
                    String provinceName = editProvinceName.getText().toString();
                    if (isEdited) {
                        cityToEdit.setName(cityName);
                        cityToEdit.setProvince(provinceName);
                        listener.updateCity();
                    } else {
                        listener.addCity(new City(cityName, provinceName));
                    }
                })
                .create();
    }
}

