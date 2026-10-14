package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationTargetViews {
    private AllocationTargetViews() {}

    public static AllocationTargetView toAllocationTargetView(AllocationTarget item) {
        return new AllocationTargetView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getName(),
                item.getEntityCode(),
                String.valueOf(item.isArchived()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationTargetView> toAllocationTargetViews(List<AllocationTarget> items) {
        List<AllocationTargetView> views = new ArrayList<>();
        for (AllocationTarget item : items) {
            views.add(toAllocationTargetView(item));
        }
        return views;
    }

    public static double sumAllocationTargetView(AllocationTargetView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedDiscount + parsedRatio;
    }
}
