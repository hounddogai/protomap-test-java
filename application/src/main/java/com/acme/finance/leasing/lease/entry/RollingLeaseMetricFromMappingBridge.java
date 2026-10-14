package com.acme.finance.leasing.lease.entry;

import com.acme.finance.leasing.remeasurement.metric.RemeasurementMapping;
import com.acme.finance.leasing.remeasurement.metric.RemeasurementRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLeaseMetricFromMappingBridge {
    private RollingLeaseMetricFromMappingBridge() {}

    public static Map<String, Double> summarizeRemeasurementMappingsForMetric(List<RemeasurementMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLeaseMetric> deriveRollingLeaseMetricsFromMapping(List<RemeasurementMapping> items) {
        List<RollingLeaseMetric> out = new ArrayList<>();
        for (RemeasurementMapping item : items) {
            RollingLeaseMetric derived = RollingLeaseMetrics.newRollingLeaseMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeRollingLeaseMetric(RollingLeaseMetric item) {
        return RemeasurementRequestPolicies.remeasurementRequestBucket(item.weightedLoad());
    }
}
