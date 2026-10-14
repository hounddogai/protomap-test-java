package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationTierViews {
    private ValidationTierViews() {}

    public static ValidationTierView toValidationTierView(ValidationTier item) {
        return new ValidationTierView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getStartsAt()),
                item.getLocale(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationTierView> toValidationTierViews(List<ValidationTier> items) {
        List<ValidationTierView> views = new ArrayList<>();
        for (ValidationTier item : items) {
            views.add(toValidationTierView(item));
        }
        return views;
    }

    public static double sumValidationTierView(ValidationTierView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedWindowDays + parsedCeiling + (double) parsedStartsAt;
    }
}
