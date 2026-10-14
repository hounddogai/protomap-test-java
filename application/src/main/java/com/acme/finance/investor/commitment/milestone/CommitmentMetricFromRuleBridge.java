package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.investor.distribution.threshold.DistributionRule;
import com.acme.finance.investor.distribution.threshold.DistributionThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentMetricFromRuleBridge {
    private CommitmentMetricFromRuleBridge() {}

    public static Map<String, Double> summarizeDistributionRulesForMetric(List<DistributionRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentMetric> deriveCommitmentMetricsFromRule(List<DistributionRule> items) {
        List<CommitmentMetric> out = new ArrayList<>();
        for (DistributionRule item : items) {
            CommitmentMetric derived = CommitmentMetrics.newCommitmentMetric(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCommitmentMetric(CommitmentMetric item) {
        return DistributionThresholdPolicies.distributionThresholdBucket(item.adjustedVolume());
    }
}
