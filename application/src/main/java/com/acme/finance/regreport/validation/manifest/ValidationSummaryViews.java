package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationSummaryViews {
    private ValidationSummaryViews() {}

    public static ValidationSummaryView toValidationSummaryView(ValidationSummary item) {
        return new ValidationSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getCostCenter(), 40),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationSummaryView> toValidationSummaryViews(List<ValidationSummary> items) {
        List<ValidationSummaryView> views = new ArrayList<>();
        for (ValidationSummary item : items) {
            views.add(toValidationSummaryView(item));
        }
        return views;
    }

    public static double sumValidationSummaryView(ValidationSummaryView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedEndsAt + (double) parsedTenorDays + (double) parsedDurationMinutes;
    }
}
