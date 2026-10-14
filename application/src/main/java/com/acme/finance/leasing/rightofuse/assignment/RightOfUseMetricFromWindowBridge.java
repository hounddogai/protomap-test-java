package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.leasing.lease.checkpoint.LeaseCheckpointPolicies;
import com.acme.finance.leasing.lease.checkpoint.LeaseWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUseMetricFromWindowBridge {
    private RightOfUseMetricFromWindowBridge() {}

    public static Map<String, Double> summarizeLeaseWindowsForMetric(List<LeaseWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUseMetric> deriveRightOfUseMetricsFromWindow(List<LeaseWindow> items) {
        List<RightOfUseMetric> out = new ArrayList<>();
        for (LeaseWindow item : items) {
            RightOfUseMetric derived = RightOfUseMetrics.newRightOfUseMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyRightOfUseMetric(RightOfUseMetric item) {
        return LeaseCheckpointPolicies.leaseCheckpointBucket(item.effectiveLoad());
    }
}
