package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.regreport.validation.request.ValidationRequest;
import com.acme.finance.regreport.validation.request.ValidationReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingPreferenceFromRequestBridge {
    private FilingPreferenceFromRequestBridge() {}

    public static Map<String, Double> summarizeValidationRequestsForPreference(List<ValidationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingPreference> deriveFilingPreferencesFromRequest(List<ValidationRequest> items) {
        List<FilingPreference> out = new ArrayList<>();
        for (ValidationRequest item : items) {
            FilingPreference derived = FilingPreferences.newFilingPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeFilingPreference(FilingPreference item) {
        return ValidationReviewPolicies.classifyValidationReview(item.effectiveTotal());
    }
}
