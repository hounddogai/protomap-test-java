package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachSegmentViews {
    private LimitBreachSegmentViews() {}

    public static LimitBreachSegmentView toLimitBreachSegmentView(LimitBreachSegment item) {
        return new LimitBreachSegmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getTenorDays()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachSegmentView> toLimitBreachSegmentViews(List<LimitBreachSegment> items) {
        List<LimitBreachSegmentView> views = new ArrayList<>();
        for (LimitBreachSegment item : items) {
            views.add(toLimitBreachSegmentView(item));
        }
        return views;
    }

    public static double sumLimitBreachSegmentView(LimitBreachSegmentView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedBatchSize + (double) parsedTenorDays;
    }
}
