package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.cashmgmt.pool.metric.LenientPoolThreshold;
import com.acme.finance.cashmgmt.pool.metric.PoolMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolRequestFromThresholdBridge {
    private PoolRequestFromThresholdBridge() {}

    public static Map<String, Double> summarizeLenientPoolThresholdsForRequest(List<LenientPoolThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientPoolThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolRequest> derivePoolRequestsFromThreshold(List<LenientPoolThreshold> items) {
        List<PoolRequest> out = new ArrayList<>();
        for (LenientPoolThreshold item : items) {
            PoolRequest derived = PoolRequests.newPoolRequest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizePoolRequest(PoolRequest item) {
        return PoolMetricPolicies.poolMetricWeight(2, true);
    }
}
