package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationRequestViews {
    private AllocationRequestViews() {}

    public static AllocationRequestView toAllocationRequestView(AllocationRequest item) {
        return new AllocationRequestView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationRequestView> toAllocationRequestViews(List<AllocationRequest> items) {
        List<AllocationRequestView> views = new ArrayList<>();
        for (AllocationRequest item : items) {
            views.add(toAllocationRequestView(item));
        }
        return views;
    }

    public static double sumAllocationRequestView(AllocationRequestView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedCreatedAt + parsedTaxRate + parsedFloorValue;
    }
}
