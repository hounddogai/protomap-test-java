package com.acme.finance.investor.nav.digest;

import com.acme.finance.investor.distribution.estimate.ManualDistributionAllocationPolicies;
import com.acme.finance.investor.distribution.estimate.SeasonalDistributionEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavPolicyFromEstimateBridge {
    private NavPolicyFromEstimateBridge() {}

    public static Map<String, Double> summarizeSeasonalDistributionEstimatesForPolicy(List<SeasonalDistributionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalDistributionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<NavPolicy> deriveNavPoliciesFromEstimate(List<SeasonalDistributionEstimate> items) {
        List<NavPolicy> out = new ArrayList<>();
        for (SeasonalDistributionEstimate item : items) {
            NavPolicy derived = NavPolicies.newNavPolicy(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceNavPolicy(NavPolicy item) {
        return ManualDistributionAllocationPolicies.manualDistributionAllocationBucket(item.netValue());
    }
}
