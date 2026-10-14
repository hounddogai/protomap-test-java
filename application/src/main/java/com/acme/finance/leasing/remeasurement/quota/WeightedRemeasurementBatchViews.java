package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRemeasurementBatchViews {
    private WeightedRemeasurementBatchViews() {}

    public static WeightedRemeasurementBatchView toWeightedRemeasurementBatchView(WeightedRemeasurementBatch item) {
        return new WeightedRemeasurementBatchView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                item.getReviewer(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRemeasurementBatchView> toWeightedRemeasurementBatchViews(List<WeightedRemeasurementBatch> items) {
        List<WeightedRemeasurementBatchView> views = new ArrayList<>();
        for (WeightedRemeasurementBatch item : items) {
            views.add(toWeightedRemeasurementBatchView(item));
        }
        return views;
    }

    public static double sumWeightedRemeasurementBatchView(WeightedRemeasurementBatchView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedCapacity + (double) parsedEndsAt + (double) parsedUpdatedAt;
    }
}
