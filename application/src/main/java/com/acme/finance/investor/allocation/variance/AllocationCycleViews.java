package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationCycleViews {
    private AllocationCycleViews() {}

    public static AllocationCycleView toAllocationCycleView(AllocationCycle item) {
        return new AllocationCycleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getName(),
                item.getSummary(),
                item.getChecksum(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationCycleView> toAllocationCycleViews(List<AllocationCycle> items) {
        List<AllocationCycleView> views = new ArrayList<>();
        for (AllocationCycle item : items) {
            views.add(toAllocationCycleView(item));
        }
        return views;
    }

    public static double sumAllocationCycleView(AllocationCycleView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedStartsAt + parsedExposure + parsedFxRate;
    }
}
