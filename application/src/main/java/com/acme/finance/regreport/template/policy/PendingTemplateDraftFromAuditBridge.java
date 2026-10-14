package com.acme.finance.regreport.template.policy;

import com.acme.finance.regreport.submission.draft.SubmissionAudit;
import com.acme.finance.regreport.submission.draft.WeightedSubmissionCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingTemplateDraftFromAuditBridge {
    private PendingTemplateDraftFromAuditBridge() {}

    public static Map<String, Double> summarizeSubmissionAuditsForDraft(List<SubmissionAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingTemplateDraft> derivePendingTemplateDraftsFromAudit(List<SubmissionAudit> items) {
        List<PendingTemplateDraft> out = new ArrayList<>();
        for (SubmissionAudit item : items) {
            PendingTemplateDraft derived = PendingTemplateDrafts.newPendingTemplateDraft(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computePendingTemplateDraft(PendingTemplateDraft item) {
        return WeightedSubmissionCyclePolicies.normalizeWeightedSubmissionCycleCode(item.getCode());
    }
}
