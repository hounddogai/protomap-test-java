package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationMetricReports {
    private AllocationMetricReports() {}

    public static AllocationMetricReport buildAllocationMetricReport(String title, List<AllocationMetric> items, Clock clock) {
        Map<String, List<AllocationMetric>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationMetric>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationMetric> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationMetricReport(title, totals, counts, clock.now());
    }
}
