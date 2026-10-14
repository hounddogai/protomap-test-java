package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.regreport.statutoryreturn.threshold.StatutoryReturnRequest;
import com.acme.finance.regreport.statutoryreturn.threshold.StatutoryReturnRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationSummaryFromRequestBridge {
    private ValidationSummaryFromRequestBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnRequestsForSummary(List<StatutoryReturnRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationSummary> deriveValidationSummariesFromRequest(List<StatutoryReturnRequest> items) {
        List<ValidationSummary> out = new ArrayList<>();
        for (StatutoryReturnRequest item : items) {
            ValidationSummary derived = ValidationSummaries.newValidationSummary(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyValidationSummary(ValidationSummary item) {
        return StatutoryReturnRequestPolicies.classifyStatutoryReturnRequest(item.adjustedLoad());
    }
}
