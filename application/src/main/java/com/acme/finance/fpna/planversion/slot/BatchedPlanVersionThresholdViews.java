package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPlanVersionThresholdViews {
    private BatchedPlanVersionThresholdViews() {}

    public static BatchedPlanVersionThresholdView toBatchedPlanVersionThresholdView(BatchedPlanVersionThreshold item) {
        return new BatchedPlanVersionThresholdView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                item.getCategory(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPlanVersionThresholdView> toBatchedPlanVersionThresholdViews(List<BatchedPlanVersionThreshold> items) {
        List<BatchedPlanVersionThresholdView> views = new ArrayList<>();
        for (BatchedPlanVersionThreshold item : items) {
            views.add(toBatchedPlanVersionThresholdView(item));
        }
        return views;
    }

    public static double sumBatchedPlanVersionThresholdView(BatchedPlanVersionThresholdView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedVersion + parsedPrincipal + parsedScore;
    }
}
