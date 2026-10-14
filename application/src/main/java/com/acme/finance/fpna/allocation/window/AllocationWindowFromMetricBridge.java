package com.acme.finance.fpna.allocation.window;

import com.acme.finance.fpna.variance.variancedraft.CappedVarianceMetric;
import com.acme.finance.fpna.variance.variancedraft.CappedVarianceMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationWindowFromMetricBridge {
    private AllocationWindowFromMetricBridge() {}

    public static Map<String, Double> summarizeCappedVarianceMetricsForWindow(List<CappedVarianceMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedVarianceMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationWindow> deriveAllocationWindowsFromMetric(List<CappedVarianceMetric> items) {
        List<AllocationWindow> out = new ArrayList<>();
        for (CappedVarianceMetric item : items) {
            AllocationWindow derived = AllocationWindows.newAllocationWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAllocationWindow(AllocationWindow item) {
        return CappedVarianceMetricPolicies.normalizeCappedVarianceMetricCode(item.getCode());
    }
}
