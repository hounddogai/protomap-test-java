package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralEstimateViews {
    private CollateralEstimateViews() {}

    public static CollateralEstimateView toCollateralEstimateView(CollateralEstimate item) {
        return new CollateralEstimateView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralEstimateView> toCollateralEstimateViews(List<CollateralEstimate> items) {
        List<CollateralEstimateView> views = new ArrayList<>();
        for (CollateralEstimate item : items) {
            views.add(toCollateralEstimateView(item));
        }
        return views;
    }

    public static double sumCollateralEstimateView(CollateralEstimateView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedAmount + parsedMaximum + (double) parsedSequence;
    }
}
