package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.regreport.template.policy.PendingTemplateDraft;
import com.acme.finance.regreport.template.policy.PendingTemplateDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedValidationPlanFromDraftBridge {
    private WeightedValidationPlanFromDraftBridge() {}

    public static Map<String, Double> summarizePendingTemplateDraftsForPlan(List<PendingTemplateDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTemplateDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedValidationPlan> deriveWeightedValidationPlansFromDraft(List<PendingTemplateDraft> items) {
        List<WeightedValidationPlan> out = new ArrayList<>();
        for (PendingTemplateDraft item : items) {
            WeightedValidationPlan derived = WeightedValidationPlans.newWeightedValidationPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeWeightedValidationPlan(WeightedValidationPlan item) {
        return PendingTemplateDraftPolicies.normalizePendingTemplateDraftCode(item.getCode());
    }
}
