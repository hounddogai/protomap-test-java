package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationSegmentViews {
    private PerformanceObligationSegmentViews() {}

    public static PerformanceObligationSegmentView toPerformanceObligationSegmentView(PerformanceObligationSegment item) {
        return new PerformanceObligationSegmentView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getFiscalPeriod(),
                item.getReviewer(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationSegmentView> toPerformanceObligationSegmentViews(List<PerformanceObligationSegment> items) {
        List<PerformanceObligationSegmentView> views = new ArrayList<>();
        for (PerformanceObligationSegment item : items) {
            views.add(toPerformanceObligationSegmentView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationSegmentView(PerformanceObligationSegmentView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedRate + (double) parsedEndsAt;
    }
}
