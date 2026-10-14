package com.acme.finance.investor.fund.variance;

import com.acme.finance.investor.allocation.assignment.AllocationBundle;
import com.acme.finance.investor.allocation.assignment.AllocationBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalFundClaimFromBundleBridge {
    private RegionalFundClaimFromBundleBridge() {}

    public static Map<String, Double> summarizeAllocationBundlesForClaim(List<AllocationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalFundClaim> deriveRegionalFundClaimsFromBundle(List<AllocationBundle> items) {
        List<RegionalFundClaim> out = new ArrayList<>();
        for (AllocationBundle item : items) {
            RegionalFundClaim derived = RegionalFundClaims.newRegionalFundClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planRegionalFundClaim(RegionalFundClaim item) {
        return AllocationBundlePolicies.allocationBundleWeight(6, true);
    }
}
