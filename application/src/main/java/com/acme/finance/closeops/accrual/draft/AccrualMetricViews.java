package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualMetricViews {
    private AccrualMetricViews() {}

    public static AccrualMetricView toAccrualMetricView(AccrualMetric item) {
        return new AccrualMetricView(
                item.getCode(),
                item.getTitle(),
                item.getCounterparty(),
                Integer.toString(item.getExpiresAt()),
                item.getRegion(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualMetricView> toAccrualMetricViews(List<AccrualMetric> items) {
        List<AccrualMetricView> views = new ArrayList<>();
        for (AccrualMetric item : items) {
            views.add(toAccrualMetricView(item));
        }
        return views;
    }

    public static double sumAccrualMetricView(AccrualMetricView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedExpiresAt + (double) parsedAttempts + parsedInterestRate;
    }
}
