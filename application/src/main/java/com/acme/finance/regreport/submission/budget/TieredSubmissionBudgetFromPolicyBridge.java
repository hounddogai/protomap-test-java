package com.acme.finance.regreport.submission.budget;

import com.acme.finance.regreport.filing.variance.FilingPolicy;
import com.acme.finance.regreport.filing.variance.FilingSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredSubmissionBudgetFromPolicyBridge {
    private TieredSubmissionBudgetFromPolicyBridge() {}

    public static Map<String, Double> summarizeFilingPoliciesForBudget(List<FilingPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredSubmissionBudget> deriveTieredSubmissionBudgetsFromPolicy(List<FilingPolicy> items) {
        List<TieredSubmissionBudget> out = new ArrayList<>();
        for (FilingPolicy item : items) {
            TieredSubmissionBudget derived = TieredSubmissionBudgets.newTieredSubmissionBudget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyTieredSubmissionBudget(TieredSubmissionBudget item) {
        return FilingSchedulePolicies.filingScheduleBucket(item.projectedVolume());
    }
}
