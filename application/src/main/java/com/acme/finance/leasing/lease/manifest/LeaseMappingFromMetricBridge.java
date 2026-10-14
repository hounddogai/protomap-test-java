package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.leasing.rightofuse.metric.SeasonalRightOfUseAuditPolicies;
import com.acme.finance.leasing.rightofuse.metric.WeightedRightOfUseMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseMappingFromMetricBridge {
    private LeaseMappingFromMetricBridge() {}

    public static Map<String, Double> summarizeWeightedRightOfUseMetricsForMapping(List<WeightedRightOfUseMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedRightOfUseMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseMapping> deriveLeaseMappingsFromMetric(List<WeightedRightOfUseMetric> items) {
        List<LeaseMapping> out = new ArrayList<>();
        for (WeightedRightOfUseMetric item : items) {
            LeaseMapping derived = LeaseMappings.newLeaseMapping(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLeaseMapping(LeaseMapping item) {
        return SeasonalRightOfUseAuditPolicies.normalizeSeasonalRightOfUseAuditCode(item.getCode());
    }
}
