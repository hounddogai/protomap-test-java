package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitThresholdViews {
    private SpendLimitThresholdViews() {}

    public static SpendLimitThresholdView toSpendLimitThresholdView(SpendLimitThreshold item) {
        return new SpendLimitThresholdView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getOwnerId(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitThresholdView> toSpendLimitThresholdViews(List<SpendLimitThreshold> items) {
        List<SpendLimitThresholdView> views = new ArrayList<>();
        for (SpendLimitThreshold item : items) {
            views.add(toSpendLimitThresholdView(item));
        }
        return views;
    }

    public static double sumSpendLimitThresholdView(SpendLimitThresholdView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedUpdatedAt + (double) parsedCapacity + parsedMaximum;
    }
}
