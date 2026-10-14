package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepThresholdViews {
    private SweepThresholdViews() {}

    public static SweepThresholdView toSweepThresholdView(SweepThreshold item) {
        return new SweepThresholdView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepThresholdView> toSweepThresholdViews(List<SweepThreshold> items) {
        List<SweepThresholdView> views = new ArrayList<>();
        for (SweepThreshold item : items) {
            views.add(toSweepThresholdView(item));
        }
        return views;
    }

    public static double sumSweepThresholdView(SweepThresholdView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedInterestRate + (double) parsedStartsAt + (double) parsedEndsAt;
    }
}
