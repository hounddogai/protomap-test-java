package com.acme.finance.regreport.validation.digest;

import com.acme.finance.regreport.template.rule.TemplateBatch;
import com.acme.finance.regreport.template.rule.WeightedTemplateBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationPreferenceFromBatchBridge {
    private ValidationPreferenceFromBatchBridge() {}

    public static Map<String, Double> summarizeTemplateBatchesForPreference(List<TemplateBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationPreference> deriveValidationPreferencesFromBatch(List<TemplateBatch> items) {
        List<ValidationPreference> out = new ArrayList<>();
        for (TemplateBatch item : items) {
            ValidationPreference derived = ValidationPreferences.newValidationPreference(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeValidationPreference(ValidationPreference item) {
        return WeightedTemplateBaselinePolicies.weightedTemplateBaselineWeight(8, true);
    }
}
