package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalSubmissionThresholdViews {
    private RegionalSubmissionThresholdViews() {}

    public static RegionalSubmissionThresholdView toRegionalSubmissionThresholdView(RegionalSubmissionThreshold item) {
        return new RegionalSubmissionThresholdView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalSubmissionThresholdView> toRegionalSubmissionThresholdViews(List<RegionalSubmissionThreshold> items) {
        List<RegionalSubmissionThresholdView> views = new ArrayList<>();
        for (RegionalSubmissionThreshold item : items) {
            views.add(toRegionalSubmissionThresholdView(item));
        }
        return views;
    }

    public static double sumRegionalSubmissionThresholdView(RegionalSubmissionThresholdView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedValueDate + parsedTaxRate + (double) parsedDurationMinutes;
    }
}
