package com.acme.finance.regreport.validation.segment;

import com.acme.finance.regreport.submission.summary.DefaultSubmissionRollupPolicies;
import com.acme.finance.regreport.submission.summary.SubmissionSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationBaselineFromSummaryBridge {
    private ValidationBaselineFromSummaryBridge() {}

    public static Map<String, Double> summarizeSubmissionSummariesForBaseline(List<SubmissionSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationBaseline> deriveValidationBaselinesFromSummary(List<SubmissionSummary> items) {
        List<ValidationBaseline> out = new ArrayList<>();
        for (SubmissionSummary item : items) {
            ValidationBaseline derived = ValidationBaselines.newValidationBaseline(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateValidationBaseline(ValidationBaseline item) {
        return DefaultSubmissionRollupPolicies.defaultSubmissionRollupBucket(item.measuredValue());
    }
}
