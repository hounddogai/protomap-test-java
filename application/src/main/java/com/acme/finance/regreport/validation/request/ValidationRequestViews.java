package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationRequestViews {
    private ValidationRequestViews() {}

    public static ValidationRequestView toValidationRequestView(ValidationRequest item) {
        return new ValidationRequestView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationRequestView> toValidationRequestViews(List<ValidationRequest> items) {
        List<ValidationRequestView> views = new ArrayList<>();
        for (ValidationRequest item : items) {
            views.add(toValidationRequestView(item));
        }
        return views;
    }

    public static double sumValidationRequestView(ValidationRequestView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedGraceDays + parsedMaximum + parsedThreshold;
    }
}
