package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.fpna.headcountplan.claim.FallbackHeadcountPlanSummary;
import com.acme.finance.fpna.headcountplan.claim.FallbackHeadcountPlanSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPlanVersionPolicyFromSummaryBridge {
    private FallbackPlanVersionPolicyFromSummaryBridge() {}

    public static Map<String, Double> summarizeFallbackHeadcountPlanSummariesForPolicy(List<FallbackHeadcountPlanSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackHeadcountPlanSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPlanVersionPolicy> deriveFallbackPlanVersionPoliciesFromSummary(List<FallbackHeadcountPlanSummary> items) {
        List<FallbackPlanVersionPolicy> out = new ArrayList<>();
        for (FallbackHeadcountPlanSummary item : items) {
            FallbackPlanVersionPolicy derived = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectFallbackPlanVersionPolicy(FallbackPlanVersionPolicy item) {
        return FallbackHeadcountPlanSummaryPolicies.normalizeFallbackHeadcountPlanSummaryCode(item.getCode());
    }
}
