package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.fpna.allocation.mapping.AllocationMapping;
import com.acme.finance.fpna.allocation.mapping.SeasonalAllocationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanBudgetFromMappingBridge {
    private FallbackHeadcountPlanBudgetFromMappingBridge() {}

    public static Map<String, Double> summarizeAllocationMappingsForBudget(List<AllocationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanBudget> deriveFallbackHeadcountPlanBudgetsFromMapping(List<AllocationMapping> items) {
        List<FallbackHeadcountPlanBudget> out = new ArrayList<>();
        for (AllocationMapping item : items) {
            FallbackHeadcountPlanBudget derived = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFallbackHeadcountPlanBudget(FallbackHeadcountPlanBudget item) {
        return SeasonalAllocationExceptionPolicies.classifySeasonalAllocationException(item.adjustedExposure());
    }
}
