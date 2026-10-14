package com.acme.finance.investor.fund.claim;

import com.acme.finance.investor.nav.threshold.WeightedNavThreshold;
import com.acme.finance.investor.nav.threshold.WeightedNavThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundClaimFromThresholdBridge {
    private FundClaimFromThresholdBridge() {}

    public static Map<String, Double> summarizeWeightedNavThresholdsForClaim(List<WeightedNavThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedNavThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FundClaim> deriveFundClaimsFromThreshold(List<WeightedNavThreshold> items) {
        List<FundClaim> out = new ArrayList<>();
        for (WeightedNavThreshold item : items) {
            FundClaim derived = FundClaims.newFundClaim(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectFundClaimExtra(FundClaim item) {
        return WeightedNavThresholdPolicies.weightedNavThresholdBucket(item.projectedTotal());
    }
}
