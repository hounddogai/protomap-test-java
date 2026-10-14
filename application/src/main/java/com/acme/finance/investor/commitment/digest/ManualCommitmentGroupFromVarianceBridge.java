package com.acme.finance.investor.commitment.digest;

import com.acme.finance.investor.capitalcall.variance.AdaptiveCapitalCallBudgetPolicies;
import com.acme.finance.investor.capitalcall.variance.AdaptiveCapitalCallVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualCommitmentGroupFromVarianceBridge {
    private ManualCommitmentGroupFromVarianceBridge() {}

    public static Map<String, Double> summarizeAdaptiveCapitalCallVariancesForGroup(List<AdaptiveCapitalCallVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveCapitalCallVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualCommitmentGroup> deriveManualCommitmentGroupsFromVariance(List<AdaptiveCapitalCallVariance> items) {
        List<ManualCommitmentGroup> out = new ArrayList<>();
        for (AdaptiveCapitalCallVariance item : items) {
            ManualCommitmentGroup derived = ManualCommitmentGroups.newManualCommitmentGroup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitManualCommitmentGroup(ManualCommitmentGroup item) {
        return AdaptiveCapitalCallBudgetPolicies.adaptiveCapitalCallBudgetWeight(3, true);
    }
}
