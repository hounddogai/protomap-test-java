package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationEstimateViews {
    private AllocationEstimateViews() {}

    public static AllocationEstimateView toAllocationEstimateView(AllocationEstimate item) {
        return new AllocationEstimateView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationEstimateView> toAllocationEstimateViews(List<AllocationEstimate> items) {
        List<AllocationEstimateView> views = new ArrayList<>();
        for (AllocationEstimate item : items) {
            views.add(toAllocationEstimateView(item));
        }
        return views;
    }

    public static double sumAllocationEstimateView(AllocationEstimateView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedLimit + (double) parsedBatchSize + parsedTaxRate;
    }
}
