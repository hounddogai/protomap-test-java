package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseBatchViews {
    private PeriodCloseBatchViews() {}

    public static PeriodCloseBatchView toPeriodCloseBatchView(PeriodCloseBatch item) {
        return new PeriodCloseBatchView(
                item.getCode(),
                item.getName(),
                item.getFiscalPeriod(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseBatchView> toPeriodCloseBatchViews(List<PeriodCloseBatch> items) {
        List<PeriodCloseBatchView> views = new ArrayList<>();
        for (PeriodCloseBatch item : items) {
            views.add(toPeriodCloseBatchView(item));
        }
        return views;
    }

    public static double sumPeriodCloseBatchView(PeriodCloseBatchView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedWindowDays + (double) parsedCreatedAt + (double) parsedCapacity;
    }
}
