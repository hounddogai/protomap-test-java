package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyReconciliationVarianceViews {
    private LegacyReconciliationVarianceViews() {}

    public static LegacyReconciliationVarianceView toLegacyReconciliationVarianceView(LegacyReconciliationVariance item) {
        return new LegacyReconciliationVarianceView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                item.getChecksum(),
                item.getReviewer(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyReconciliationVarianceView> toLegacyReconciliationVarianceViews(List<LegacyReconciliationVariance> items) {
        List<LegacyReconciliationVarianceView> views = new ArrayList<>();
        for (LegacyReconciliationVariance item : items) {
            views.add(toLegacyReconciliationVarianceView(item));
        }
        return views;
    }

    public static double sumLegacyReconciliationVarianceView(LegacyReconciliationVarianceView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedVersion + (double) parsedRetries;
    }
}
