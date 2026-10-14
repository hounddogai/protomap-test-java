package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.credit.collateral.threshold.PendingCollateralMetricPolicies;
import com.acme.finance.credit.collateral.threshold.PendingCollateralThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalCollateralCycleFromThresholdBridge {
    private RegionalCollateralCycleFromThresholdBridge() {}

    public static Map<String, Double> summarizePendingCollateralThresholdsForCycle(List<PendingCollateralThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCollateralThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalCollateralCycle> deriveRegionalCollateralCyclesFromThreshold(List<PendingCollateralThreshold> items) {
        List<RegionalCollateralCycle> out = new ArrayList<>();
        for (PendingCollateralThreshold item : items) {
            RegionalCollateralCycle derived = RegionalCollateralCycles.newRegionalCollateralCycle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalCollateralCycle(RegionalCollateralCycle item) {
        return PendingCollateralMetricPolicies.classifyPendingCollateralMetric(item.effectiveLoad());
    }
}
