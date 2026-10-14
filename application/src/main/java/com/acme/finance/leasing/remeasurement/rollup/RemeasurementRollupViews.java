package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementRollupViews {
    private RemeasurementRollupViews() {}

    public static RemeasurementRollupView toRemeasurementRollupView(RemeasurementRollup item) {
        return new RemeasurementRollupView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementRollupView> toRemeasurementRollupViews(List<RemeasurementRollup> items) {
        List<RemeasurementRollupView> views = new ArrayList<>();
        for (RemeasurementRollup item : items) {
            views.add(toRemeasurementRollupView(item));
        }
        return views;
    }

    public static double sumRemeasurementRollupView(RemeasurementRollupView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedFloorValue + (double) parsedRetries + (double) parsedWindowDays;
    }
}
