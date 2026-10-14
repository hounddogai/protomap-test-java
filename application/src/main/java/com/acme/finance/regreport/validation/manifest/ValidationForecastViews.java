package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationForecastViews {
    private ValidationForecastViews() {}

    public static ValidationForecastView toValidationForecastView(ValidationForecast item) {
        return new ValidationForecastView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationForecastView> toValidationForecastViews(List<ValidationForecast> items) {
        List<ValidationForecastView> views = new ArrayList<>();
        for (ValidationForecast item : items) {
            views.add(toValidationForecastView(item));
        }
        return views;
    }

    public static double sumValidationForecastView(ValidationForecastView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMinimum + parsedWeight + parsedMargin;
    }
}
