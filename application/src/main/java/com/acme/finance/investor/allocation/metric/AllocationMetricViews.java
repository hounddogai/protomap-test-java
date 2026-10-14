package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationMetricViews {
    private AllocationMetricViews() {}

    public static AllocationMetricView toAllocationMetricView(AllocationMetric item) {
        return new AllocationMetricView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCounterparty(),
                item.getCategory(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationMetricView> toAllocationMetricViews(List<AllocationMetric> items) {
        List<AllocationMetricView> views = new ArrayList<>();
        for (AllocationMetric item : items) {
            views.add(toAllocationMetricView(item));
        }
        return views;
    }

    public static double sumAllocationMetricView(AllocationMetricView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedScore + (double) parsedRetries;
    }
}
