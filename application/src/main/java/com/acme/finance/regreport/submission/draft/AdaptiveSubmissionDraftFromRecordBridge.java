package com.acme.finance.regreport.submission.draft;

import com.acme.finance.regreport.template.draft.FallbackTemplateRecord;
import com.acme.finance.regreport.template.draft.FallbackTemplateRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveSubmissionDraftFromRecordBridge {
    private AdaptiveSubmissionDraftFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackTemplateRecordsForDraft(List<FallbackTemplateRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackTemplateRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveSubmissionDraft> deriveAdaptiveSubmissionDraftsFromRecord(List<FallbackTemplateRecord> items) {
        List<AdaptiveSubmissionDraft> out = new ArrayList<>();
        for (FallbackTemplateRecord item : items) {
            AdaptiveSubmissionDraft derived = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAdaptiveSubmissionDraft(AdaptiveSubmissionDraft item) {
        return FallbackTemplateRecordPolicies.normalizeFallbackTemplateRecordCode(item.getCode());
    }
}
