package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacySpendLimitWindowViews {
    private LegacySpendLimitWindowViews() {}

    public static LegacySpendLimitWindowView toLegacySpendLimitWindowView(LegacySpendLimitWindow item) {
        return new LegacySpendLimitWindowView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getEntityCode(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getUpdatedAt()),
                item.getCurrency(),
                item.getCostCenter(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacySpendLimitWindowView> toLegacySpendLimitWindowViews(List<LegacySpendLimitWindow> items) {
        List<LegacySpendLimitWindowView> views = new ArrayList<>();
        for (LegacySpendLimitWindow item : items) {
            views.add(toLegacySpendLimitWindowView(item));
        }
        return views;
    }

    public static double sumLegacySpendLimitWindowView(LegacySpendLimitWindowView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedAttempts + parsedMaximum + (double) parsedUpdatedAt;
    }
}
