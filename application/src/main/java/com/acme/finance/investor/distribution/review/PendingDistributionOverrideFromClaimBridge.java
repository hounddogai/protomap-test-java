package com.acme.finance.investor.distribution.review;

import com.acme.finance.investor.allocation.claim.AllocationClaim;
import com.acme.finance.investor.allocation.claim.AllocationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingDistributionOverrideFromClaimBridge {
    private PendingDistributionOverrideFromClaimBridge() {}

    public static Map<String, Double> summarizeAllocationClaimsForOverride(List<AllocationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingDistributionOverride> derivePendingDistributionOverridesFromClaim(List<AllocationClaim> items) {
        List<PendingDistributionOverride> out = new ArrayList<>();
        for (AllocationClaim item : items) {
            PendingDistributionOverride derived = PendingDistributionOverrides.newPendingDistributionOverride(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPendingDistributionOverride(PendingDistributionOverride item) {
        return AllocationClaimPolicies.normalizeAllocationClaimCode(item.getCode());
    }
}
