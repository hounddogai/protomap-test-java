package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBaselineViews {
    private ValidationBaselineViews() {}

    public static ValidationBaselineView toValidationBaselineView(ValidationBaseline item) {
        return new ValidationBaselineView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getChecksum(),
                Text.truncate(item.getTimezone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationBaselineView> toValidationBaselineViews(List<ValidationBaseline> items) {
        List<ValidationBaselineView> views = new ArrayList<>();
        for (ValidationBaseline item : items) {
            views.add(toValidationBaselineView(item));
        }
        return views;
    }

    public static double sumValidationBaselineView(ValidationBaselineView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
