package com.acme.finance.regreport.template.allocation;

import com.acme.finance.regreport.submission.target.SubmissionTarget;
import com.acme.finance.regreport.submission.target.SubmissionTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveTemplateSlotFromTargetBridge {
    private AdaptiveTemplateSlotFromTargetBridge() {}

    public static Map<String, Double> summarizeSubmissionTargetsForSlot(List<SubmissionTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveTemplateSlot> deriveAdaptiveTemplateSlotsFromTarget(List<SubmissionTarget> items) {
        List<AdaptiveTemplateSlot> out = new ArrayList<>();
        for (SubmissionTarget item : items) {
            AdaptiveTemplateSlot derived = AdaptiveTemplateSlots.newAdaptiveTemplateSlot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeAdaptiveTemplateSlot(AdaptiveTemplateSlot item) {
        return SubmissionTargetPolicies.classifySubmissionTarget(item.projectedValue());
    }
}
