package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanSummaryViews {
    private FallbackHeadcountPlanSummaryViews() {}

    public static FallbackHeadcountPlanSummaryView toFallbackHeadcountPlanSummaryView(FallbackHeadcountPlanSummary item) {
        return new FallbackHeadcountPlanSummaryView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                item.getUnit(),
                String.valueOf(item.isVisible()),
                item.getSegment(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackHeadcountPlanSummaryView> toFallbackHeadcountPlanSummaryViews(List<FallbackHeadcountPlanSummary> items) {
        List<FallbackHeadcountPlanSummaryView> views = new ArrayList<>();
        for (FallbackHeadcountPlanSummary item : items) {
            views.add(toFallbackHeadcountPlanSummaryView(item));
        }
        return views;
    }

    public static double sumFallbackHeadcountPlanSummaryView(FallbackHeadcountPlanSummaryView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedRetries + parsedTaxRate + parsedThreshold;
    }
}
