package com.acme.finance.investor.fund.claim;

import com.acme.finance.investor.allocation.claim.AllocationClaimPolicies;
import com.acme.finance.investor.allocation.claim.AllocationRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundClaimFromRollupBridge {
    private FundClaimFromRollupBridge() {}

    public static Map<String, Double> summarizeAllocationRollupsForClaim(List<AllocationRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FundClaim> deriveFundClaimsFromRollup(List<AllocationRollup> items) {
        List<FundClaim> out = new ArrayList<>();
        for (AllocationRollup item : items) {
            FundClaim derived = FundClaims.newFundClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectFundClaim(FundClaim item) {
        return AllocationClaimPolicies.normalizeAllocationClaimCode(item.getCode());
    }
}
