package com.acme.finance.regreport.validation.profile;

import com.acme.finance.regreport.validation.mapping.CappedValidationThresholdPolicies;
import com.acme.finance.regreport.validation.mapping.ValidationMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationScoreFromMappingBridge {
    private ValidationScoreFromMappingBridge() {}

    public static Map<String, Double> summarizeValidationMappingsForScore(List<ValidationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationScore> deriveValidationScoresFromMapping(List<ValidationMapping> items) {
        List<ValidationScore> out = new ArrayList<>();
        for (ValidationMapping item : items) {
            ValidationScore derived = ValidationScores.newValidationScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planValidationScore(ValidationScore item) {
        return CappedValidationThresholdPolicies.classifyCappedValidationThreshold(item.effectiveTotal());
    }
}
