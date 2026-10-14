package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationSegmentViews {
    private ValidationSegmentViews() {}

    public static ValidationSegmentView toValidationSegmentView(ValidationSegment item) {
        return new ValidationSegmentView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationSegmentView> toValidationSegmentViews(List<ValidationSegment> items) {
        List<ValidationSegmentView> views = new ArrayList<>();
        for (ValidationSegment item : items) {
            views.add(toValidationSegmentView(item));
        }
        return views;
    }

    public static double sumValidationSegmentView(ValidationSegmentView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedRate + parsedAmount + (double) parsedQuantity;
    }
}
