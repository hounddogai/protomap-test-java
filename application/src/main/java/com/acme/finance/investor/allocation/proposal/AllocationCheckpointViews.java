package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationCheckpointViews {
    private AllocationCheckpointViews() {}

    public static AllocationCheckpointView toAllocationCheckpointView(AllocationCheckpoint item) {
        return new AllocationCheckpointView(
                item.getCode(),
                item.getName(),
                item.getLedgerCode(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isVisible()),
                item.getRegion(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationCheckpointView> toAllocationCheckpointViews(List<AllocationCheckpoint> items) {
        List<AllocationCheckpointView> views = new ArrayList<>();
        for (AllocationCheckpoint item : items) {
            views.add(toAllocationCheckpointView(item));
        }
        return views;
    }

    public static double sumAllocationCheckpointView(AllocationCheckpointView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedGraceDays + (double) parsedBatchSize + parsedWeight;
    }
}
