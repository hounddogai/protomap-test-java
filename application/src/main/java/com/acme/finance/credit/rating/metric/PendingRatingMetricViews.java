package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRatingMetricViews {
    private PendingRatingMetricViews() {}

    public static PendingRatingMetricView toPendingRatingMetricView(PendingRatingMetric item) {
        return new PendingRatingMetricView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isActive()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingRatingMetricView> toPendingRatingMetricViews(List<PendingRatingMetric> items) {
        List<PendingRatingMetricView> views = new ArrayList<>();
        for (PendingRatingMetric item : items) {
            views.add(toPendingRatingMetricView(item));
        }
        return views;
    }

    public static double sumPendingRatingMetricView(PendingRatingMetricView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
