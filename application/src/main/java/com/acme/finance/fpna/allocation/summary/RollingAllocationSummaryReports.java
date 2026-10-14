package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingAllocationSummaryReports {
    private RollingAllocationSummaryReports() {}

    public static RollingAllocationSummaryReport buildRollingAllocationSummaryReport(String title, List<RollingAllocationSummary> items, Clock clock) {
        Map<String, List<RollingAllocationSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingAllocationSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingAllocationSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingAllocationSummaryReport(title, totals, counts, clock.now());
    }
}
