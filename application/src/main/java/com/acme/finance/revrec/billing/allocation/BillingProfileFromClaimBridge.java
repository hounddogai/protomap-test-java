package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.revrec.performanceobligation.exception.AdaptivePerformanceObligationClaim;
import com.acme.finance.revrec.performanceobligation.exception.GlobalPerformanceObligationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingProfileFromClaimBridge {
    private BillingProfileFromClaimBridge() {}

    public static Map<String, Double> summarizeAdaptivePerformanceObligationClaimsForProfile(List<AdaptivePerformanceObligationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptivePerformanceObligationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BillingProfile> deriveBillingProfilesFromClaim(List<AdaptivePerformanceObligationClaim> items) {
        List<BillingProfile> out = new ArrayList<>();
        for (AdaptivePerformanceObligationClaim item : items) {
            BillingProfile derived = BillingProfiles.newBillingProfile(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBillingProfile(BillingProfile item) {
        return GlobalPerformanceObligationExceptionPolicies.classifyGlobalPerformanceObligationException(
                item.adjustedLoad());
    }
}
