package com.acme.finance.fpna.planversion.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPlanVersionSegmentViews {
    private WeightedPlanVersionSegmentViews() {}

    public static WeightedPlanVersionSegmentView toWeightedPlanVersionSegmentView(WeightedPlanVersionSegment item) {
        return new WeightedPlanVersionSegmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPlanVersionSegmentView> toWeightedPlanVersionSegmentViews(List<WeightedPlanVersionSegment> items) {
        List<WeightedPlanVersionSegmentView> views = new ArrayList<>();
        for (WeightedPlanVersionSegment item : items) {
            views.add(toWeightedPlanVersionSegmentView(item));
        }
        return views;
    }

    public static double sumWeightedPlanVersionSegmentView(WeightedPlanVersionSegmentView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedRetries + parsedMinimum + parsedFloorValue;
    }
}
