package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.credit.limitbreach.metric.LimitBreachMetric;
import com.acme.finance.credit.limitbreach.metric.ManualLimitBreachGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantExceptionFromMetricBridge {
    private CovenantExceptionFromMetricBridge() {}

    public static Map<String, Double> summarizeLimitBreachMetricsForException(List<LimitBreachMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantException> deriveCovenantExceptionsFromMetric(List<LimitBreachMetric> items) {
        List<CovenantException> out = new ArrayList<>();
        for (LimitBreachMetric item : items) {
            CovenantException derived = CovenantExceptions.newCovenantException(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCovenantException(CovenantException item) {
        return ManualLimitBreachGroupPolicies.manualLimitBreachGroupBucket(item.adjustedExposure());
    }
}
