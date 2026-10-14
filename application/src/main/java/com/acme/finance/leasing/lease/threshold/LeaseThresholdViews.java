package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseThresholdViews {
    private LeaseThresholdViews() {}

    public static LeaseThresholdView toLeaseThresholdView(LeaseThreshold item) {
        return new LeaseThresholdView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getNotes(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseThresholdView> toLeaseThresholdViews(List<LeaseThreshold> items) {
        List<LeaseThresholdView> views = new ArrayList<>();
        for (LeaseThreshold item : items) {
            views.add(toLeaseThresholdView(item));
        }
        return views;
    }

    public static double sumLeaseThresholdView(LeaseThresholdView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedBatchSize + (double) parsedGraceDays + parsedBudget;
    }
}
