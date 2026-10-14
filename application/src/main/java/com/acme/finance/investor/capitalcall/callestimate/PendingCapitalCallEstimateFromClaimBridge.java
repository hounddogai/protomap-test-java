package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.investor.fund.claim.FundClaim;
import com.acme.finance.investor.fund.claim.FundNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCapitalCallEstimateFromClaimBridge {
    private PendingCapitalCallEstimateFromClaimBridge() {}

    public static Map<String, Double> summarizeFundClaimsForEstimate(List<FundClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCapitalCallEstimate> derivePendingCapitalCallEstimatesFromClaim(List<FundClaim> items) {
        List<PendingCapitalCallEstimate> out = new ArrayList<>();
        for (FundClaim item : items) {
            PendingCapitalCallEstimate derived = PendingCapitalCallEstimates.newPendingCapitalCallEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planPendingCapitalCallEstimate(PendingCapitalCallEstimate item) {
        return FundNoticePolicies.fundNoticeWeight(5, true);
    }
}
