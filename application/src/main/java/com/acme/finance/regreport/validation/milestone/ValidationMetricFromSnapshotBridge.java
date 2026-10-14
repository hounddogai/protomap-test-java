package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.regreport.filing.checkpoint.FilingSnapshot;
import com.acme.finance.regreport.filing.checkpoint.FilingWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationMetricFromSnapshotBridge {
    private ValidationMetricFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFilingSnapshotsForMetric(List<FilingSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationMetric> deriveValidationMetricsFromSnapshot(List<FilingSnapshot> items) {
        List<ValidationMetric> out = new ArrayList<>();
        for (FilingSnapshot item : items) {
            ValidationMetric derived = ValidationMetrics.newValidationMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeValidationMetric(ValidationMetric item) {
        return FilingWindowPolicies.filingWindowWeight(1, true);
    }
}
