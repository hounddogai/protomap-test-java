package com.acme.finance.investor.distribution.variance;

import com.acme.finance.investor.distribution.proposal.DistributionMilestone;
import com.acme.finance.investor.distribution.proposal.PendingDistributionRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionVarianceFromMilestoneBridge {
    private DistributionVarianceFromMilestoneBridge() {}

    public static Map<String, Double> summarizeDistributionMilestonesForVariance(List<DistributionMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionVariance> deriveDistributionVariancesFromMilestone(List<DistributionMilestone> items) {
        List<DistributionVariance> out = new ArrayList<>();
        for (DistributionMilestone item : items) {
            DistributionVariance derived = DistributionVariances.newDistributionVariance(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileDistributionVariance(DistributionVariance item) {
        return PendingDistributionRulePolicies.pendingDistributionRuleWeight(6, true);
    }
}
