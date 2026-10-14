package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationMappingViews {
    private ValidationMappingViews() {}

    public static ValidationMappingView toValidationMappingView(ValidationMapping item) {
        return new ValidationMappingView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getDurationMinutes()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationMappingView> toValidationMappingViews(List<ValidationMapping> items) {
        List<ValidationMappingView> views = new ArrayList<>();
        for (ValidationMapping item : items) {
            views.add(toValidationMappingView(item));
        }
        return views;
    }

    public static double sumValidationMappingView(ValidationMappingView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedBudget + (double) parsedDurationMinutes + parsedFloorValue;
    }
}
