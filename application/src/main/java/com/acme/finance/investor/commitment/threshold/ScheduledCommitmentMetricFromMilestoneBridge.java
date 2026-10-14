package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.investor.distribution.proposal.DistributionMilestone;
import com.acme.finance.investor.distribution.proposal.PendingDistributionRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledCommitmentMetricFromMilestoneBridge {
    private ScheduledCommitmentMetricFromMilestoneBridge() {}

    public static Map<String, Double> summarizeDistributionMilestonesForMetric(List<DistributionMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledCommitmentMetric> deriveScheduledCommitmentMetricsFromMilestone(List<DistributionMilestone> items) {
        List<ScheduledCommitmentMetric> out = new ArrayList<>();
        for (DistributionMilestone item : items) {
            ScheduledCommitmentMetric derived = ScheduledCommitmentMetrics.newScheduledCommitmentMetric(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileScheduledCommitmentMetric(ScheduledCommitmentMetric item) {
        return PendingDistributionRulePolicies.normalizePendingDistributionRuleCode(item.getCode());
    }
}
