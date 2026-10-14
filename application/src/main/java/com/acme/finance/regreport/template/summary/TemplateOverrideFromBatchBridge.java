package com.acme.finance.regreport.template.summary;

import com.acme.finance.regreport.submission.request.FallbackSubmissionBatch;
import com.acme.finance.regreport.submission.request.ManualSubmissionExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateOverrideFromBatchBridge {
    private TemplateOverrideFromBatchBridge() {}

    public static Map<String, Double> summarizeFallbackSubmissionBatchesForOverride(List<FallbackSubmissionBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackSubmissionBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateOverride> deriveTemplateOverridesFromBatch(List<FallbackSubmissionBatch> items) {
        List<TemplateOverride> out = new ArrayList<>();
        for (FallbackSubmissionBatch item : items) {
            TemplateOverride derived = TemplateOverrides.newTemplateOverride(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyTemplateOverride(TemplateOverride item) {
        return ManualSubmissionExceptionPolicies.normalizeManualSubmissionExceptionCode(item.getCode());
    }
}
