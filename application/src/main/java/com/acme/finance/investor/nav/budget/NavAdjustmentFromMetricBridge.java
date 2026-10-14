package com.acme.finance.investor.nav.budget;

import com.acme.finance.investor.commitment.threshold.DefaultCommitmentThresholdPolicies;
import com.acme.finance.investor.commitment.threshold.ScheduledCommitmentMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavAdjustmentFromMetricBridge {
    private NavAdjustmentFromMetricBridge() {}

    public static Map<String, Double> summarizeScheduledCommitmentMetricsForAdjustment(List<ScheduledCommitmentMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledCommitmentMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavAdjustment> deriveNavAdjustmentsFromMetric(List<ScheduledCommitmentMetric> items) {
        List<NavAdjustment> out = new ArrayList<>();
        for (ScheduledCommitmentMetric item : items) {
            NavAdjustment derived = NavAdjustments.newNavAdjustment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveNavAdjustment(NavAdjustment item) {
        return DefaultCommitmentThresholdPolicies.defaultCommitmentThresholdBucket(item.measuredValue());
    }
}
