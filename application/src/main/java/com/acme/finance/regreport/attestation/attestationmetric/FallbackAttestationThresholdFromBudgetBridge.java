package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.regreport.submission.submissionbudget.PendingSubmissionBudget;
import com.acme.finance.regreport.submission.submissionbudget.PendingSubmissionBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackAttestationThresholdFromBudgetBridge {
    private FallbackAttestationThresholdFromBudgetBridge() {}

    public static Map<String, Double> summarizePendingSubmissionBudgetsForThreshold(List<PendingSubmissionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingSubmissionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackAttestationThreshold> deriveFallbackAttestationThresholdsFromBudget(List<PendingSubmissionBudget> items) {
        List<FallbackAttestationThreshold> out = new ArrayList<>();
        for (PendingSubmissionBudget item : items) {
            FallbackAttestationThreshold derived = FallbackAttestationThresholds.newFallbackAttestationThreshold(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankFallbackAttestationThreshold(FallbackAttestationThreshold item) {
        return PendingSubmissionBudgetPolicies.classifyPendingSubmissionBudget(item.adjustedLoad());
    }
}
