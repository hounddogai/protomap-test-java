package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.leasing.remeasurement.quota.RemeasurementQuota;
import com.acme.finance.leasing.remeasurement.quota.WeightedRemeasurementBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackRemeasurementRollupFromQuotaBridge {
    private FallbackRemeasurementRollupFromQuotaBridge() {}

    public static Map<String, Double> summarizeRemeasurementQuotasForRollup(List<RemeasurementQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackRemeasurementRollup> deriveFallbackRemeasurementRollupsFromQuota(List<RemeasurementQuota> items) {
        List<FallbackRemeasurementRollup> out = new ArrayList<>();
        for (RemeasurementQuota item : items) {
            FallbackRemeasurementRollup derived = FallbackRemeasurementRollups.newFallbackRemeasurementRollup(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileFallbackRemeasurementRollup(FallbackRemeasurementRollup item) {
        return WeightedRemeasurementBatchPolicies.classifyWeightedRemeasurementBatch(item.netValue());
    }
}
