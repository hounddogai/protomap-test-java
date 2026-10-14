package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingValidationMappingViews {
    private RollingValidationMappingViews() {}

    public static RollingValidationMappingView toRollingValidationMappingView(RollingValidationMapping item) {
        return new RollingValidationMappingView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingValidationMappingView> toRollingValidationMappingViews(List<RollingValidationMapping> items) {
        List<RollingValidationMappingView> views = new ArrayList<>();
        for (RollingValidationMapping item : items) {
            views.add(toRollingValidationMappingView(item));
        }
        return views;
    }

    public static double sumRollingValidationMappingView(RollingValidationMappingView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedQuantity + parsedWeight;
    }
}
