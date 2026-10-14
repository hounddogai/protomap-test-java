package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationAllocationViews {
    private PerformanceObligationAllocationViews() {}

    public static PerformanceObligationAllocationView toPerformanceObligationAllocationView(PerformanceObligationAllocation item) {
        return new PerformanceObligationAllocationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getContactEmail(),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationAllocationView> toPerformanceObligationAllocationViews(List<PerformanceObligationAllocation> items) {
        List<PerformanceObligationAllocationView> views = new ArrayList<>();
        for (PerformanceObligationAllocation item : items) {
            views.add(toPerformanceObligationAllocationView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationAllocationView(PerformanceObligationAllocationView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedWindowDays + (double) parsedTenorDays + parsedCost;
    }
}
