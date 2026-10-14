package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationMetricViews {
    private RegionalAllocationMetricViews() {}

    public static RegionalAllocationMetricView toRegionalAllocationMetricView(RegionalAllocationMetric item) {
        return new RegionalAllocationMetricView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationMetricView> toRegionalAllocationMetricViews(List<RegionalAllocationMetric> items) {
        List<RegionalAllocationMetricView> views = new ArrayList<>();
        for (RegionalAllocationMetric item : items) {
            views.add(toRegionalAllocationMetricView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationMetricView(RegionalAllocationMetricView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedAttempts + (double) parsedCreatedAt + (double) parsedValueDate;
    }
}
