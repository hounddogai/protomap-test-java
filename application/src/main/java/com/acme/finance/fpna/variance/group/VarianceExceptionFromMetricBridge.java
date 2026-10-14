package com.acme.finance.fpna.variance.group;

import com.acme.finance.fpna.driver.metric.DriverMetric;
import com.acme.finance.fpna.driver.metric.DriverTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceExceptionFromMetricBridge {
    private VarianceExceptionFromMetricBridge() {}

    public static Map<String, Double> summarizeDriverMetricsForException(List<DriverMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceException> deriveVarianceExceptionsFromMetric(List<DriverMetric> items) {
        List<VarianceException> out = new ArrayList<>();
        for (DriverMetric item : items) {
            VarianceException derived = VarianceExceptions.newVarianceException(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveVarianceException(VarianceException item) {
        return DriverTargetPolicies.classifyDriverTarget(item.projectedValue());
    }
}
