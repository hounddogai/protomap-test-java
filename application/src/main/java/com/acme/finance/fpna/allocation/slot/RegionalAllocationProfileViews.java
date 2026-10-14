package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationProfileViews {
    private RegionalAllocationProfileViews() {}

    public static RegionalAllocationProfileView toRegionalAllocationProfileView(RegionalAllocationProfile item) {
        return new RegionalAllocationProfileView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getRetries()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationProfileView> toRegionalAllocationProfileViews(List<RegionalAllocationProfile> items) {
        List<RegionalAllocationProfileView> views = new ArrayList<>();
        for (RegionalAllocationProfile item : items) {
            views.add(toRegionalAllocationProfileView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationProfileView(RegionalAllocationProfileView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedRate + (double) parsedStartsAt + parsedMaximum;
    }
}
