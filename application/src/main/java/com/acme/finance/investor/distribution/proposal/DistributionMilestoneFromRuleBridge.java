package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.investor.commitment.window.CommitmentRule;
import com.acme.finance.investor.commitment.window.CommitmentRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionMilestoneFromRuleBridge {
    private DistributionMilestoneFromRuleBridge() {}

    public static Map<String, Double> summarizeCommitmentRulesForMilestone(List<CommitmentRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionMilestone> deriveDistributionMilestonesFromRule(List<CommitmentRule> items) {
        List<DistributionMilestone> out = new ArrayList<>();
        for (CommitmentRule item : items) {
            DistributionMilestone derived = DistributionMilestones.newDistributionMilestone(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignDistributionMilestone(DistributionMilestone item) {
        return CommitmentRulePolicies.classifyCommitmentRule(item.weightedValue());
    }
}
