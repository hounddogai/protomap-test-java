package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationMappingViews {
    private AllocationMappingViews() {}

    public static AllocationMappingView toAllocationMappingView(AllocationMapping item) {
        return new AllocationMappingView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationMappingView> toAllocationMappingViews(List<AllocationMapping> items) {
        List<AllocationMappingView> views = new ArrayList<>();
        for (AllocationMapping item : items) {
            views.add(toAllocationMappingView(item));
        }
        return views;
    }

    public static double sumAllocationMappingView(AllocationMappingView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedUpdatedAt + (double) parsedRevision + parsedMaximum;
    }
}
