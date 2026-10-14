package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRatingSummaryViews {
    private ScheduledRatingSummaryViews() {}

    public static ScheduledRatingSummaryView toScheduledRatingSummaryView(ScheduledRatingSummary item) {
        return new ScheduledRatingSummaryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getGlAccount(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCategory(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRatingSummaryView> toScheduledRatingSummaryViews(List<ScheduledRatingSummary> items) {
        List<ScheduledRatingSummaryView> views = new ArrayList<>();
        for (ScheduledRatingSummary item : items) {
            views.add(toScheduledRatingSummaryView(item));
        }
        return views;
    }

    public static double sumScheduledRatingSummaryView(ScheduledRatingSummaryView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedBatchSize + parsedRatio + parsedMinimum;
    }
}
