package com.acme.finance.investor.allocation.metric;

import com.acme.finance.investor.distribution.adjustment.DistributionRecord;
import com.acme.finance.investor.distribution.adjustment.DistributionRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationMetricFromRecordBridge {
    private AllocationMetricFromRecordBridge() {}

    public static Map<String, Double> summarizeDistributionRecordsForMetric(List<DistributionRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationMetric> deriveAllocationMetricsFromRecord(List<DistributionRecord> items) {
        List<AllocationMetric> out = new ArrayList<>();
        for (DistributionRecord item : items) {
            AllocationMetric derived = AllocationMetrics.newAllocationMetric(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAllocationMetric(AllocationMetric item) {
        return DistributionRecordPolicies.normalizeDistributionRecordCode(item.getCode());
    }
}
