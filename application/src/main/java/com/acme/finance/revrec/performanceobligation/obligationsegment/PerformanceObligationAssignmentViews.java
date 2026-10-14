package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationAssignmentViews {
    private PerformanceObligationAssignmentViews() {}

    public static PerformanceObligationAssignmentView toPerformanceObligationAssignmentView(PerformanceObligationAssignment item) {
        return new PerformanceObligationAssignmentView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getValueDate()),
                item.getLocale(),
                item.getRegion(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationAssignmentView> toPerformanceObligationAssignmentViews(List<PerformanceObligationAssignment> items) {
        List<PerformanceObligationAssignmentView> views = new ArrayList<>();
        for (PerformanceObligationAssignment item : items) {
            views.add(toPerformanceObligationAssignmentView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationAssignmentView(PerformanceObligationAssignmentView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedRatio + (double) parsedValueDate + (double) parsedUpdatedAt;
    }
}
