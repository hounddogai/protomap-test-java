package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.investor.capitalcall.budget.CapitalCallBudgetPolicies;
import com.acme.finance.investor.capitalcall.budget.CapitalCallDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallClaimFromDigestBridge {
    private CapitalCallClaimFromDigestBridge() {}

    public static Map<String, Double> summarizeCapitalCallDigestsForClaim(List<CapitalCallDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallClaim> deriveCapitalCallClaimsFromDigest(List<CapitalCallDigest> items) {
        List<CapitalCallClaim> out = new ArrayList<>();
        for (CapitalCallDigest item : items) {
            CapitalCallClaim derived = CapitalCallClaims.newCapitalCallClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double classifyCapitalCallClaimExtra(CapitalCallClaim item) {
        return CapitalCallBudgetPolicies.capitalCallBudgetWeight(2, true);
    }
}
