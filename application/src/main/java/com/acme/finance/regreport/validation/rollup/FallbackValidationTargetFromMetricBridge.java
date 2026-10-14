package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.regreport.submission.metric.SubmissionAgreementPolicies;
import com.acme.finance.regreport.submission.metric.SubmissionMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackValidationTargetFromMetricBridge {
    private FallbackValidationTargetFromMetricBridge() {}

    public static Map<String, Double> summarizeSubmissionMetricsForTarget(List<SubmissionMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackValidationTarget> deriveFallbackValidationTargetsFromMetric(List<SubmissionMetric> items) {
        List<FallbackValidationTarget> out = new ArrayList<>();
        for (SubmissionMetric item : items) {
            FallbackValidationTarget derived = FallbackValidationTargets.newFallbackValidationTarget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectFallbackValidationTarget(FallbackValidationTarget item) {
        return SubmissionAgreementPolicies.classifySubmissionAgreement(item.projectedVolume());
    }
}
