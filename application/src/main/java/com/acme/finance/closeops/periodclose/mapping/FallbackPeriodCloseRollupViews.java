package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPeriodCloseRollupViews {
    private FallbackPeriodCloseRollupViews() {}

    public static FallbackPeriodCloseRollupView toFallbackPeriodCloseRollupView(FallbackPeriodCloseRollup item) {
        return new FallbackPeriodCloseRollupView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBookingDate()),
                item.getSource(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getTimezone(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPeriodCloseRollupView> toFallbackPeriodCloseRollupViews(List<FallbackPeriodCloseRollup> items) {
        List<FallbackPeriodCloseRollupView> views = new ArrayList<>();
        for (FallbackPeriodCloseRollup item : items) {
            views.add(toFallbackPeriodCloseRollupView(item));
        }
        return views;
    }

    public static double sumFallbackPeriodCloseRollupView(FallbackPeriodCloseRollupView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedRate + parsedScore + (double) parsedBookingDate;
    }
}
