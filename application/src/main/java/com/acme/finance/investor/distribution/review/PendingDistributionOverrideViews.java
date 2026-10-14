package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDistributionOverrideViews {
    private PendingDistributionOverrideViews() {}

    public static PendingDistributionOverrideView toPendingDistributionOverrideView(PendingDistributionOverride item) {
        return new PendingDistributionOverrideView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDistributionOverrideView> toPendingDistributionOverrideViews(List<PendingDistributionOverride> items) {
        List<PendingDistributionOverrideView> views = new ArrayList<>();
        for (PendingDistributionOverride item : items) {
            views.add(toPendingDistributionOverrideView(item));
        }
        return views;
    }

    public static double sumPendingDistributionOverrideView(PendingDistributionOverrideView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedFxRate + (double) parsedPriority;
    }
}
