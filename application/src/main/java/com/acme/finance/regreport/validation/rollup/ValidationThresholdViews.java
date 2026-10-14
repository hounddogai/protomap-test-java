package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationThresholdViews {
    private ValidationThresholdViews() {}

    public static ValidationThresholdView toValidationThresholdView(ValidationThreshold item) {
        return new ValidationThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getRevision()),
                item.getChannel(),
                String.valueOf(item.isPinned()),
                item.getTitle(),
                Text.truncate(item.getUnit(), 40),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationThresholdView> toValidationThresholdViews(List<ValidationThreshold> items) {
        List<ValidationThresholdView> views = new ArrayList<>();
        for (ValidationThreshold item : items) {
            views.add(toValidationThresholdView(item));
        }
        return views;
    }

    public static double sumValidationThresholdView(ValidationThresholdView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedRevision + (double) parsedQuantity + (double) parsedBookingDate;
    }
}
