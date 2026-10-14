package com.acme.finance.revrec.billing.metric;

import com.acme.finance.revrec.billing.snapshot.ScheduledBillingCheckpoint;
import com.acme.finance.revrec.billing.snapshot.ScheduledBillingCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientBillingMetricFromCheckpointBridge {
    private LenientBillingMetricFromCheckpointBridge() {}

    public static Map<String, Double> summarizeScheduledBillingCheckpointsForMetric(List<ScheduledBillingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledBillingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LenientBillingMetric> deriveLenientBillingMetricsFromCheckpoint(List<ScheduledBillingCheckpoint> items) {
        List<LenientBillingMetric> out = new ArrayList<>();
        for (ScheduledBillingCheckpoint item : items) {
            LenientBillingMetric derived = LenientBillingMetrics.newLenientBillingMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleLenientBillingMetric(LenientBillingMetric item) {
        return ScheduledBillingCheckpointPolicies.scheduledBillingCheckpointWeight(1, true);
    }
}
