package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.closeops.reconciliation.adjustment.FallbackReconciliationAdjustmentPolicies;
import com.acme.finance.closeops.reconciliation.adjustment.ReconciliationForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultReconciliationSnapshotFromForecastBridge {
    private DefaultReconciliationSnapshotFromForecastBridge() {}

    public static Map<String, Double> summarizeReconciliationForecastsForSnapshot(List<ReconciliationForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultReconciliationSnapshot> deriveDefaultReconciliationSnapshotsFromForecast(List<ReconciliationForecast> items) {
        List<DefaultReconciliationSnapshot> out = new ArrayList<>();
        for (ReconciliationForecast item : items) {
            DefaultReconciliationSnapshot derived = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateDefaultReconciliationSnapshot(DefaultReconciliationSnapshot item) {
        return FallbackReconciliationAdjustmentPolicies.classifyFallbackReconciliationAdjustment(item.weightedTotal());
    }
}
