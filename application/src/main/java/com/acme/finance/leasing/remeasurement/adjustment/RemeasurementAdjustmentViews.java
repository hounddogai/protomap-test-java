package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementAdjustmentViews {
    private RemeasurementAdjustmentViews() {}

    public static RemeasurementAdjustmentView toRemeasurementAdjustmentView(RemeasurementAdjustment item) {
        return new RemeasurementAdjustmentView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isVisible()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementAdjustmentView> toRemeasurementAdjustmentViews(List<RemeasurementAdjustment> items) {
        List<RemeasurementAdjustmentView> views = new ArrayList<>();
        for (RemeasurementAdjustment item : items) {
            views.add(toRemeasurementAdjustmentView(item));
        }
        return views;
    }

    public static double sumRemeasurementAdjustmentView(RemeasurementAdjustmentView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedInterestRate + parsedCeiling + (double) parsedRetries;
    }
}
