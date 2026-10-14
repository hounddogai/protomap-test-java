package com.acme.finance.investor.commitment.window;

import com.acme.finance.investor.commitment.forecast.CommitmentSummaryPolicies;
import com.acme.finance.investor.commitment.forecast.CommitmentThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentRuleFromThresholdBridge {
    private CommitmentRuleFromThresholdBridge() {}

    public static Map<String, Double> summarizeCommitmentThresholdsForRule(List<CommitmentThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentRule> deriveCommitmentRulesFromThreshold(List<CommitmentThreshold> items) {
        List<CommitmentRule> out = new ArrayList<>();
        for (CommitmentThreshold item : items) {
            CommitmentRule derived = CommitmentRules.newCommitmentRule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceCommitmentRule(CommitmentRule item) {
        return CommitmentSummaryPolicies.commitmentSummaryWeight(5, true);
    }
}
