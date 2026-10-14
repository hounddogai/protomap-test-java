package com.acme.finance.regreport.validation.quota;

import com.acme.finance.regreport.template.preference.TemplateEntryPolicies;
import com.acme.finance.regreport.template.preference.TemplateThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationBundleFromThresholdBridge {
    private ValidationBundleFromThresholdBridge() {}

    public static Map<String, Double> summarizeTemplateThresholdsForBundle(List<TemplateThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationBundle> deriveValidationBundlesFromThreshold(List<TemplateThreshold> items) {
        List<ValidationBundle> out = new ArrayList<>();
        for (TemplateThreshold item : items) {
            ValidationBundle derived = ValidationBundles.newValidationBundle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectValidationBundle(ValidationBundle item) {
        return TemplateEntryPolicies.normalizeTemplateEntryCode(item.getCode());
    }
}
