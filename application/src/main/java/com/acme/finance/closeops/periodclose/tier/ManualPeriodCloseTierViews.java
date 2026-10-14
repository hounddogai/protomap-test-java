package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPeriodCloseTierViews {
    private ManualPeriodCloseTierViews() {}

    public static ManualPeriodCloseTierView toManualPeriodCloseTierView(ManualPeriodCloseTier item) {
        return new ManualPeriodCloseTierView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPeriodCloseTierView> toManualPeriodCloseTierViews(List<ManualPeriodCloseTier> items) {
        List<ManualPeriodCloseTierView> views = new ArrayList<>();
        for (ManualPeriodCloseTier item : items) {
            views.add(toManualPeriodCloseTierView(item));
        }
        return views;
    }

    public static double sumManualPeriodCloseTierView(ManualPeriodCloseTierView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedWeight + (double) parsedBatchSize + (double) parsedCreatedAt;
    }
}
