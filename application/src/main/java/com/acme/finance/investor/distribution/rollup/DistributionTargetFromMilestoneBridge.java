package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.investor.commitment.milestone.CommitmentMilestone;
import com.acme.finance.investor.commitment.milestone.CommitmentMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionTargetFromMilestoneBridge {
    private DistributionTargetFromMilestoneBridge() {}

    public static Map<String, Double> summarizeCommitmentMilestonesForTarget(List<CommitmentMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionTarget> deriveDistributionTargetsFromMilestone(List<CommitmentMilestone> items) {
        List<DistributionTarget> out = new ArrayList<>();
        for (CommitmentMilestone item : items) {
            DistributionTarget derived = DistributionTargets.newDistributionTarget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleDistributionTarget(DistributionTarget item) {
        return CommitmentMilestonePolicies.normalizeCommitmentMilestoneCode(item.getCode());
    }
}
