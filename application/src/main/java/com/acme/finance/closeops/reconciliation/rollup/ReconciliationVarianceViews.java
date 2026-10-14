package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationVarianceViews {
    private ReconciliationVarianceViews() {}

    public static ReconciliationVarianceView toReconciliationVarianceView(ReconciliationVariance item) {
        return new ReconciliationVarianceView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationVarianceView> toReconciliationVarianceViews(List<ReconciliationVariance> items) {
        List<ReconciliationVarianceView> views = new ArrayList<>();
        for (ReconciliationVariance item : items) {
            views.add(toReconciliationVarianceView(item));
        }
        return views;
    }

    public static double sumReconciliationVarianceView(ReconciliationVarianceView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedAttempts + (double) parsedPriority + parsedMaximum;
    }
}
