package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.regreport.submission.submissionbudget.PendingSubmissionBudget;
import com.acme.finance.regreport.submission.submissionbudget.PendingSubmissionBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationCycleFromBudgetBridge {
    private ValidationCycleFromBudgetBridge() {}

    public static Map<String, Double> summarizePendingSubmissionBudgetsForCycle(List<PendingSubmissionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingSubmissionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationCycle> deriveValidationCyclesFromBudget(List<PendingSubmissionBudget> items) {
        List<ValidationCycle> out = new ArrayList<>();
        for (PendingSubmissionBudget item : items) {
            ValidationCycle derived = ValidationCycles.newValidationCycle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankValidationCycle(ValidationCycle item) {
        return PendingSubmissionBudgetPolicies.pendingSubmissionBudgetBucket(item.projectedVolume());
    }
}
