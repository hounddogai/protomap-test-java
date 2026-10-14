package com.acme.finance.regreport.template.rule;

import com.acme.finance.regreport.validation.proposal.ScheduledValidationPlan;
import com.acme.finance.regreport.validation.proposal.ScheduledValidationPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateBatchFromPlanBridge {
    private TemplateBatchFromPlanBridge() {}

    public static Map<String, Double> summarizeScheduledValidationPlansForBatch(List<ScheduledValidationPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledValidationPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateBatch> deriveTemplateBatchesFromPlan(List<ScheduledValidationPlan> items) {
        List<TemplateBatch> out = new ArrayList<>();
        for (ScheduledValidationPlan item : items) {
            TemplateBatch derived = TemplateBatches.newTemplateBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeTemplateBatch(TemplateBatch item) {
        return ScheduledValidationPlanPolicies.classifyScheduledValidationPlan(item.measuredValue());
    }
}
