package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.investor.distribution.claim.DistributionEstimate;
import com.acme.finance.investor.distribution.claim.DistributionEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionMilestoneFromEstimateBridge {
    private DistributionMilestoneFromEstimateBridge() {}

    public static Map<String, Double> summarizeDistributionEstimatesForMilestone(List<DistributionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionMilestone> deriveDistributionMilestonesFromEstimate(List<DistributionEstimate> items) {
        List<DistributionMilestone> out = new ArrayList<>();
        for (DistributionEstimate item : items) {
            DistributionMilestone derived = DistributionMilestones.newDistributionMilestone(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreDistributionMilestone(DistributionMilestone item) {
        return DistributionEstimatePolicies.distributionEstimateBucket(item.weightedValue());
    }
}
