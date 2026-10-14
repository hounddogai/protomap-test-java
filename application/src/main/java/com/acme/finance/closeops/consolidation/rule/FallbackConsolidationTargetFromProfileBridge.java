package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.closeops.accrual.claim.AccrualProfile;
import com.acme.finance.closeops.accrual.claim.AccrualProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackConsolidationTargetFromProfileBridge {
    private FallbackConsolidationTargetFromProfileBridge() {}

    public static Map<String, Double> summarizeAccrualProfilesForTarget(List<AccrualProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackConsolidationTarget> deriveFallbackConsolidationTargetsFromProfile(List<AccrualProfile> items) {
        List<FallbackConsolidationTarget> out = new ArrayList<>();
        for (AccrualProfile item : items) {
            FallbackConsolidationTarget derived = FallbackConsolidationTargets.newFallbackConsolidationTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyFallbackConsolidationTargetExtra(FallbackConsolidationTarget item) {
        return AccrualProfilePolicies.accrualProfileBucket(item.weightedLoad());
    }
}
