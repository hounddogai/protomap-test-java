package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.credit.limitbreach.recorditem.GlobalLimitBreachBudgetPolicies;
import com.acme.finance.credit.limitbreach.recorditem.LimitBreachTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackExposureMappingFromTargetBridge {
    private FallbackExposureMappingFromTargetBridge() {}

    public static Map<String, Double> summarizeLimitBreachTargetsForMapping(List<LimitBreachTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackExposureMapping> deriveFallbackExposureMappingsFromTarget(List<LimitBreachTarget> items) {
        List<FallbackExposureMapping> out = new ArrayList<>();
        for (LimitBreachTarget item : items) {
            FallbackExposureMapping derived = FallbackExposureMappings.newFallbackExposureMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectFallbackExposureMapping(FallbackExposureMapping item) {
        return GlobalLimitBreachBudgetPolicies.normalizeGlobalLimitBreachBudgetCode(item.getCode());
    }
}
