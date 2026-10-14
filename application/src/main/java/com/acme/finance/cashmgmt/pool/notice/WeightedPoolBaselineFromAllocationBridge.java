package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.cashmgmt.forecast.plan.ForecastAllocation;
import com.acme.finance.cashmgmt.forecast.plan.ForecastPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPoolBaselineFromAllocationBridge {
    private WeightedPoolBaselineFromAllocationBridge() {}

    public static Map<String, Double> summarizeForecastAllocationsForBaseline(List<ForecastAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPoolBaseline> deriveWeightedPoolBaselinesFromAllocation(List<ForecastAllocation> items) {
        List<WeightedPoolBaseline> out = new ArrayList<>();
        for (ForecastAllocation item : items) {
            WeightedPoolBaseline derived = WeightedPoolBaselines.newWeightedPoolBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveWeightedPoolBaseline(WeightedPoolBaseline item) {
        return ForecastPlanPolicies.normalizeForecastPlanCode(item.getCode());
    }
}
