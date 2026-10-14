package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.regreport.submission.adjustment.SubmissionBudget;
import com.acme.finance.regreport.submission.adjustment.SubmissionOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnDigestFromBudgetBridge {
    private StatutoryReturnDigestFromBudgetBridge() {}

    public static Map<String, Double> summarizeSubmissionBudgetsForDigest(List<SubmissionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnDigest> deriveStatutoryReturnDigestsFromBudget(List<SubmissionBudget> items) {
        List<StatutoryReturnDigest> out = new ArrayList<>();
        for (SubmissionBudget item : items) {
            StatutoryReturnDigest derived = StatutoryReturnDigests.newStatutoryReturnDigest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignStatutoryReturnDigest(StatutoryReturnDigest item) {
        return SubmissionOverridePolicies.normalizeSubmissionOverrideCode(item.getCode());
    }
}
