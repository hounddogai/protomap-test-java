package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.fpna.allocation.summary.RollingAllocationSummary;
import com.acme.finance.fpna.allocation.summary.RollingAllocationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedPlanVersionVarianceFromSummaryBridge {
    private CappedPlanVersionVarianceFromSummaryBridge() {}

    public static Map<String, Double> summarizeRollingAllocationSummariesForVariance(List<RollingAllocationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingAllocationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedPlanVersionVariance> deriveCappedPlanVersionVariancesFromSummary(List<RollingAllocationSummary> items) {
        List<CappedPlanVersionVariance> out = new ArrayList<>();
        for (RollingAllocationSummary item : items) {
            CappedPlanVersionVariance derived = CappedPlanVersionVariances.newCappedPlanVersionVariance(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleCappedPlanVersionVariance(CappedPlanVersionVariance item) {
        return RollingAllocationSummaryPolicies.normalizeRollingAllocationSummaryCode(item.getCode());
    }
}
