package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingMetricViews {
    private WithholdingMetricViews() {}

    public static WithholdingMetricView toWithholdingMetricView(WithholdingMetric item) {
        return new WithholdingMetricView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingMetricView> toWithholdingMetricViews(List<WithholdingMetric> items) {
        List<WithholdingMetricView> views = new ArrayList<>();
        for (WithholdingMetric item : items) {
            views.add(toWithholdingMetricView(item));
        }
        return views;
    }

    public static double sumWithholdingMetricView(WithholdingMetricView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedBookingDate + parsedScore + (double) parsedCreatedAt;
    }
}
