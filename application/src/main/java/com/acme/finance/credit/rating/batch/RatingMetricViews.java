package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingMetricViews {
    private RatingMetricViews() {}

    public static RatingMetricView toRatingMetricView(RatingMetric item) {
        return new RatingMetricView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingMetricView> toRatingMetricViews(List<RatingMetric> items) {
        List<RatingMetricView> views = new ArrayList<>();
        for (RatingMetric item : items) {
            views.add(toRatingMetricView(item));
        }
        return views;
    }

    public static double sumRatingMetricView(RatingMetricView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedStartsAt + (double) parsedEndsAt + parsedInterestRate;
    }
}
