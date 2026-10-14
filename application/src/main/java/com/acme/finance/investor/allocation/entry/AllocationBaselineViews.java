package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationBaselineViews {
    private AllocationBaselineViews() {}

    public static AllocationBaselineView toAllocationBaselineView(AllocationBaseline item) {
        return new AllocationBaselineView(
                item.getCode(),
                item.getLabel(),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                item.getFiscalPeriod(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getSource(), 40),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationBaselineView> toAllocationBaselineViews(List<AllocationBaseline> items) {
        List<AllocationBaselineView> views = new ArrayList<>();
        for (AllocationBaseline item : items) {
            views.add(toAllocationBaselineView(item));
        }
        return views;
    }

    public static double sumAllocationBaselineView(AllocationBaselineView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedBatchSize + (double) parsedLimit + (double) parsedStartsAt;
    }
}
