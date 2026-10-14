package com.acme.finance.regreport.filing.audit;

import com.acme.finance.regreport.submission.adjustment.SubmissionBudgetPolicies;
import com.acme.finance.regreport.submission.adjustment.SubmissionPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingFilingDraftFromPlanBridge {
    private PendingFilingDraftFromPlanBridge() {}

    public static Map<String, Double> summarizeSubmissionPlansForDraft(List<SubmissionPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingFilingDraft> derivePendingFilingDraftsFromPlan(List<SubmissionPlan> items) {
        List<PendingFilingDraft> out = new ArrayList<>();
        for (SubmissionPlan item : items) {
            PendingFilingDraft derived = PendingFilingDrafts.newPendingFilingDraft(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchPendingFilingDraft(PendingFilingDraft item) {
        return SubmissionBudgetPolicies.submissionBudgetBucket(item.projectedValue());
    }
}
