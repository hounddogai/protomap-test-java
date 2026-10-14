package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.regreport.attestation.window.AttestationPolicyPolicies;
import com.acme.finance.regreport.attestation.window.AttestationWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingSubmissionBudgetFromWindowBridge {
    private PendingSubmissionBudgetFromWindowBridge() {}

    public static Map<String, Double> summarizeAttestationWindowsForBudget(List<AttestationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingSubmissionBudget> derivePendingSubmissionBudgetsFromWindow(List<AttestationWindow> items) {
        List<PendingSubmissionBudget> out = new ArrayList<>();
        for (AttestationWindow item : items) {
            PendingSubmissionBudget derived = PendingSubmissionBudgets.newPendingSubmissionBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingSubmissionBudget(PendingSubmissionBudget item) {
        return AttestationPolicyPolicies.attestationPolicyBucket(item.projectedExposure());
    }
}
