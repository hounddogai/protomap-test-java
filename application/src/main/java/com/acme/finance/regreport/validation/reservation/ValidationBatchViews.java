package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBatchViews {
    private ValidationBatchViews() {}

    public static ValidationBatchView toValidationBatchView(ValidationBatch item) {
        return new ValidationBatchView(
                item.getCode(),
                item.getLabel(),
                item.getChecksum(),
                item.getSegment(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationBatchView> toValidationBatchViews(List<ValidationBatch> items) {
        List<ValidationBatchView> views = new ArrayList<>();
        for (ValidationBatch item : items) {
            views.add(toValidationBatchView(item));
        }
        return views;
    }

    public static double sumValidationBatchView(ValidationBatchView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
