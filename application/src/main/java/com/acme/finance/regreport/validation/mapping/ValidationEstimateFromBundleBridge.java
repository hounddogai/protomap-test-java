package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.regreport.validation.quota.ValidationBundle;
import com.acme.finance.regreport.validation.quota.ValidationBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationEstimateFromBundleBridge {
    private ValidationEstimateFromBundleBridge() {}

    public static Map<String, Double> summarizeValidationBundlesForEstimate(List<ValidationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationEstimate> deriveValidationEstimatesFromBundle(List<ValidationBundle> items) {
        List<ValidationEstimate> out = new ArrayList<>();
        for (ValidationBundle item : items) {
            ValidationEstimate derived = ValidationEstimates.newValidationEstimate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignValidationEstimate(ValidationEstimate item) {
        return ValidationBundlePolicies.normalizeValidationBundleCode(item.getCode());
    }
}
