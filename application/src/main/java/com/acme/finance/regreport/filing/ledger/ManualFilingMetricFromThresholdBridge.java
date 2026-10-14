package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.regreport.validation.rollup.ValidationThreshold;
import com.acme.finance.regreport.validation.rollup.ValidationThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualFilingMetricFromThresholdBridge {
    private ManualFilingMetricFromThresholdBridge() {}

    public static Map<String, Double> summarizeValidationThresholdsForMetric(List<ValidationThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualFilingMetric> deriveManualFilingMetricsFromThreshold(List<ValidationThreshold> items) {
        List<ManualFilingMetric> out = new ArrayList<>();
        for (ValidationThreshold item : items) {
            ManualFilingMetric derived = ManualFilingMetrics.newManualFilingMetric(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveManualFilingMetric(ManualFilingMetric item) {
        return ValidationThresholdPolicies.validationThresholdBucket(item.effectiveValue());
    }
}
