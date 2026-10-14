package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationWindowViews {
    private AllocationWindowViews() {}

    public static AllocationWindowView toAllocationWindowView(AllocationWindow item) {
        return new AllocationWindowView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                item.getName(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationWindowView> toAllocationWindowViews(List<AllocationWindow> items) {
        List<AllocationWindowView> views = new ArrayList<>();
        for (AllocationWindow item : items) {
            views.add(toAllocationWindowView(item));
        }
        return views;
    }

    public static double sumAllocationWindowView(AllocationWindowView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedUpdatedAt + parsedPrincipal;
    }
}
