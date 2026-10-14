package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationRollupViews {
    private ValidationRollupViews() {}

    public static ValidationRollupView toValidationRollupView(ValidationRollup item) {
        return new ValidationRollupView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationRollupView> toValidationRollupViews(List<ValidationRollup> items) {
        List<ValidationRollupView> views = new ArrayList<>();
        for (ValidationRollup item : items) {
            views.add(toValidationRollupView(item));
        }
        return views;
    }

    public static double sumValidationRollupView(ValidationRollupView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedTenorDays + parsedMargin + parsedAmount;
    }
}
