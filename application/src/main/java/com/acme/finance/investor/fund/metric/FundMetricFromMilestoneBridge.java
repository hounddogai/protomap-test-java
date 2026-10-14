package com.acme.finance.investor.fund.metric;

import com.acme.finance.investor.commitment.milestone.CommitmentAssignmentPolicies;
import com.acme.finance.investor.commitment.milestone.CommitmentMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundMetricFromMilestoneBridge {
    private FundMetricFromMilestoneBridge() {}

    public static Map<String, Double> summarizeCommitmentMilestonesForMetric(List<CommitmentMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FundMetric> deriveFundMetricsFromMilestone(List<CommitmentMilestone> items) {
        List<FundMetric> out = new ArrayList<>();
        for (CommitmentMilestone item : items) {
            FundMetric derived = FundMetrics.newFundMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchFundMetric(FundMetric item) {
        return CommitmentAssignmentPolicies.commitmentAssignmentWeight(8, true);
    }
}
