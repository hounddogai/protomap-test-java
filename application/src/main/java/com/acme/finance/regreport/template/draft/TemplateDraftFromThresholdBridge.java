package com.acme.finance.regreport.template.draft;

import com.acme.finance.regreport.submission.threshold.PendingSubmissionOverridePolicies;
import com.acme.finance.regreport.submission.threshold.TieredSubmissionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateDraftFromThresholdBridge {
    private TemplateDraftFromThresholdBridge() {}

    public static Map<String, Double> summarizeTieredSubmissionThresholdsForDraft(List<TieredSubmissionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredSubmissionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateDraft> deriveTemplateDraftsFromThreshold(List<TieredSubmissionThreshold> items) {
        List<TemplateDraft> out = new ArrayList<>();
        for (TieredSubmissionThreshold item : items) {
            TemplateDraft derived = TemplateDrafts.newTemplateDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTemplateDraft(TemplateDraft item) {
        return PendingSubmissionOverridePolicies.classifyPendingSubmissionOverride(item.adjustedTotal());
    }
}
