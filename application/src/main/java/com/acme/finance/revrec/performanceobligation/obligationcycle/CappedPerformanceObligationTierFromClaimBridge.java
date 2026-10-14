package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.revrec.performanceobligation.exception.AdaptivePerformanceObligationClaim;
import com.acme.finance.revrec.performanceobligation.exception.AdaptivePerformanceObligationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedPerformanceObligationTierFromClaimBridge {
    private CappedPerformanceObligationTierFromClaimBridge() {}

    public static Map<String, Double> summarizeAdaptivePerformanceObligationClaimsForTier(List<AdaptivePerformanceObligationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptivePerformanceObligationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedPerformanceObligationTier> deriveCappedPerformanceObligationTiersFromClaim(List<AdaptivePerformanceObligationClaim> items) {
        List<CappedPerformanceObligationTier> out = new ArrayList<>();
        for (AdaptivePerformanceObligationClaim item : items) {
            CappedPerformanceObligationTier derived = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyCappedPerformanceObligationTier(CappedPerformanceObligationTier item) {
        return AdaptivePerformanceObligationClaimPolicies.classifyAdaptivePerformanceObligationClaim(item.netTotal());
    }
}
