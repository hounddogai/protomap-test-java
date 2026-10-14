package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCashPositionBundleViews {
    private PendingCashPositionBundleViews() {}

    public static PendingCashPositionBundleView toPendingCashPositionBundleView(PendingCashPositionBundle item) {
        return new PendingCashPositionBundleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCashPositionBundleView> toPendingCashPositionBundleViews(List<PendingCashPositionBundle> items) {
        List<PendingCashPositionBundleView> views = new ArrayList<>();
        for (PendingCashPositionBundle item : items) {
            views.add(toPendingCashPositionBundleView(item));
        }
        return views;
    }

    public static double sumPendingCashPositionBundleView(PendingCashPositionBundleView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedMaximum + parsedInterestRate + (double) parsedValueDate;
    }
}
