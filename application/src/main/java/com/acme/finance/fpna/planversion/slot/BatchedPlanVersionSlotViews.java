package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPlanVersionSlotViews {
    private BatchedPlanVersionSlotViews() {}

    public static BatchedPlanVersionSlotView toBatchedPlanVersionSlotView(BatchedPlanVersionSlot item) {
        return new BatchedPlanVersionSlotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPlanVersionSlotView> toBatchedPlanVersionSlotViews(List<BatchedPlanVersionSlot> items) {
        List<BatchedPlanVersionSlotView> views = new ArrayList<>();
        for (BatchedPlanVersionSlot item : items) {
            views.add(toBatchedPlanVersionSlotView(item));
        }
        return views;
    }

    public static double sumBatchedPlanVersionSlotView(BatchedPlanVersionSlotView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedFxRate + parsedWeight + parsedInterestRate;
    }
}
