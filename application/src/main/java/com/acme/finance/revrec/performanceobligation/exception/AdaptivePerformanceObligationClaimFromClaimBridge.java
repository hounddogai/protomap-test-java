package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.revrec.performanceobligation.claim.ManualPerformanceObligationEntryPolicies;
import com.acme.finance.revrec.performanceobligation.claim.PerformanceObligationClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptivePerformanceObligationClaimFromClaimBridge {
    private AdaptivePerformanceObligationClaimFromClaimBridge() {}

    public static Map<String, Double> summarizePerformanceObligationClaimsForClaim(List<PerformanceObligationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptivePerformanceObligationClaim> deriveAdaptivePerformanceObligationClaimsFromClaim(List<PerformanceObligationClaim> items) {
        List<AdaptivePerformanceObligationClaim> out = new ArrayList<>();
        for (PerformanceObligationClaim item : items) {
            AdaptivePerformanceObligationClaim derived = AdaptivePerformanceObligationClaims.newAdaptivePerformanceObligationClaim(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAdaptivePerformanceObligationClaim(AdaptivePerformanceObligationClaim item) {
        return ManualPerformanceObligationEntryPolicies.manualPerformanceObligationEntryBucket(
                item.projectedExposure());
    }
}
