package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationEstimateViews {
    private ValidationEstimateViews() {}

    public static ValidationEstimateView toValidationEstimateView(ValidationEstimate item) {
        return new ValidationEstimateView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationEstimateView> toValidationEstimateViews(List<ValidationEstimate> items) {
        List<ValidationEstimateView> views = new ArrayList<>();
        for (ValidationEstimate item : items) {
            views.add(toValidationEstimateView(item));
        }
        return views;
    }

    public static double sumValidationEstimateView(ValidationEstimateView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedTaxRate + parsedExposure;
    }
}
