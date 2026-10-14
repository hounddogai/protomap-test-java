package com.acme.finance.regreport.validation.digest;

import com.acme.finance.regreport.submission.submissionrequest.AdaptiveSubmissionThreshold;
import com.acme.finance.regreport.submission.submissionrequest.SubmissionPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationPreferenceFromThresholdBridge {
    private ValidationPreferenceFromThresholdBridge() {}

    public static Map<String, Double> summarizeAdaptiveSubmissionThresholdsForPreference(List<AdaptiveSubmissionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveSubmissionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationPreference> deriveValidationPreferencesFromThreshold(List<AdaptiveSubmissionThreshold> items) {
        List<ValidationPreference> out = new ArrayList<>();
        for (AdaptiveSubmissionThreshold item : items) {
            ValidationPreference derived = ValidationPreferences.newValidationPreference(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignValidationPreference(ValidationPreference item) {
        return SubmissionPreferencePolicies.classifySubmissionPreference(item.effectiveTotal());
    }
}
