package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.investor.nav.batch.ManualNavBudget;
import com.acme.finance.investor.nav.batch.NavBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentPlanFromBudgetBridge {
    private CommitmentPlanFromBudgetBridge() {}

    public static Map<String, Double> summarizeManualNavBudgetsForPlan(List<ManualNavBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualNavBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentPlan> deriveCommitmentPlansFromBudget(List<ManualNavBudget> items) {
        List<CommitmentPlan> out = new ArrayList<>();
        for (ManualNavBudget item : items) {
            CommitmentPlan derived = CommitmentPlans.newCommitmentPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCommitmentPlan(CommitmentPlan item) {
        return NavBatchPolicies.classifyNavBatch(item.weightedValue());
    }
}
