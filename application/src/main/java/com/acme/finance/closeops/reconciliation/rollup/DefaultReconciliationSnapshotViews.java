package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultReconciliationSnapshotViews {
    private DefaultReconciliationSnapshotViews() {}

    public static DefaultReconciliationSnapshotView toDefaultReconciliationSnapshotView(DefaultReconciliationSnapshot item) {
        return new DefaultReconciliationSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultReconciliationSnapshotView> toDefaultReconciliationSnapshotViews(List<DefaultReconciliationSnapshot> items) {
        List<DefaultReconciliationSnapshotView> views = new ArrayList<>();
        for (DefaultReconciliationSnapshot item : items) {
            views.add(toDefaultReconciliationSnapshotView(item));
        }
        return views;
    }

    public static double sumDefaultReconciliationSnapshotView(DefaultReconciliationSnapshotView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedBudget + parsedCost + parsedRatio;
    }
}
