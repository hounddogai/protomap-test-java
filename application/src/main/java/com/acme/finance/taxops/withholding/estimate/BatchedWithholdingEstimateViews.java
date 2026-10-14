package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedWithholdingEstimateViews {
    private BatchedWithholdingEstimateViews() {}

    public static BatchedWithholdingEstimateView toBatchedWithholdingEstimateView(BatchedWithholdingEstimate item) {
        return new BatchedWithholdingEstimateView(
                item.getCode(),
                item.getLabel(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedWithholdingEstimateView> toBatchedWithholdingEstimateViews(List<BatchedWithholdingEstimate> items) {
        List<BatchedWithholdingEstimateView> views = new ArrayList<>();
        for (BatchedWithholdingEstimate item : items) {
            views.add(toBatchedWithholdingEstimateView(item));
        }
        return views;
    }

    public static double sumBatchedWithholdingEstimateView(BatchedWithholdingEstimateView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedThreshold + (double) parsedCapacity + parsedExposure;
    }
}
