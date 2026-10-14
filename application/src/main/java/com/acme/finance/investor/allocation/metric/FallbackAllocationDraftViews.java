package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackAllocationDraftViews {
    private FallbackAllocationDraftViews() {}

    public static FallbackAllocationDraftView toFallbackAllocationDraftView(FallbackAllocationDraft item) {
        return new FallbackAllocationDraftView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackAllocationDraftView> toFallbackAllocationDraftViews(List<FallbackAllocationDraft> items) {
        List<FallbackAllocationDraftView> views = new ArrayList<>();
        for (FallbackAllocationDraft item : items) {
            views.add(toFallbackAllocationDraftView(item));
        }
        return views;
    }

    public static double sumFallbackAllocationDraftView(FallbackAllocationDraftView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedBatchSize + parsedCeiling;
    }
}
