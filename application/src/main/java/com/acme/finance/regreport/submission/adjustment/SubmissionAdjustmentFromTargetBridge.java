package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.regreport.validation.target.ValidationTarget;
import com.acme.finance.regreport.validation.target.ValidationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionAdjustmentFromTargetBridge {
    private SubmissionAdjustmentFromTargetBridge() {}

    public static Map<String, Double> summarizeValidationTargetsForAdjustment(List<ValidationTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionAdjustment> deriveSubmissionAdjustmentsFromTarget(List<ValidationTarget> items) {
        List<SubmissionAdjustment> out = new ArrayList<>();
        for (ValidationTarget item : items) {
            SubmissionAdjustment derived = SubmissionAdjustments.newSubmissionAdjustment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeSubmissionAdjustment(SubmissionAdjustment item) {
        return ValidationVariancePolicies.classifyValidationVariance(item.adjustedLoad());
    }
}
