package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.leasing.lease.entry.RollingLeaseMetric;
import com.acme.finance.leasing.lease.entry.WeightedLeaseCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseBatchFromMetricBridge {
    private LeaseBatchFromMetricBridge() {}

    public static Map<String, Double> summarizeRollingLeaseMetricsForBatch(List<RollingLeaseMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingLeaseMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseBatch> deriveLeaseBatchesFromMetric(List<RollingLeaseMetric> items) {
        List<LeaseBatch> out = new ArrayList<>();
        for (RollingLeaseMetric item : items) {
            LeaseBatch derived = LeaseBatches.newLeaseBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planLeaseBatch(LeaseBatch item) {
        return WeightedLeaseCheckpointPolicies.weightedLeaseCheckpointBucket(item.projectedTotal());
    }
}
