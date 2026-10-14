package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionClaimViews {
    private DistributionClaimViews() {}

    public static DistributionClaimView toDistributionClaimView(DistributionClaim item) {
        return new DistributionClaimView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBatchSize()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionClaimView> toDistributionClaimViews(List<DistributionClaim> items) {
        List<DistributionClaimView> views = new ArrayList<>();
        for (DistributionClaim item : items) {
            views.add(toDistributionClaimView(item));
        }
        return views;
    }

    public static double sumDistributionClaimView(DistributionClaimView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedBudget + (double) parsedQuantity + parsedFxRate;
    }
}
