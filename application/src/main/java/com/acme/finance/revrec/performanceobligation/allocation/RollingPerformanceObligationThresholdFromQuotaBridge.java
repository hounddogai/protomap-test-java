package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.revrec.contract.quota.DefaultContractGroupPolicies;
import com.acme.finance.revrec.contract.quota.TieredContractQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingPerformanceObligationThresholdFromQuotaBridge {
    private RollingPerformanceObligationThresholdFromQuotaBridge() {}

    public static Map<String, Double> summarizeTieredContractQuotasForThreshold(List<TieredContractQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredContractQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingPerformanceObligationThreshold> deriveRollingPerformanceObligationThresholdsFromQuota(List<TieredContractQuota> items) {
        List<RollingPerformanceObligationThreshold> out = new ArrayList<>();
        for (TieredContractQuota item : items) {
            RollingPerformanceObligationThreshold derived = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchRollingPerformanceObligationThreshold(RollingPerformanceObligationThreshold item) {
        return DefaultContractGroupPolicies.normalizeDefaultContractGroupCode(item.getCode());
    }
}
