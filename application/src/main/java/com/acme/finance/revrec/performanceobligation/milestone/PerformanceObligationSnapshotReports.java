package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerformanceObligationSnapshotReports {
    private PerformanceObligationSnapshotReports() {}

    public static PerformanceObligationSnapshotReport buildPerformanceObligationSnapshotReport(String title, List<PerformanceObligationSnapshot> items, Clock clock) {
        Map<String, List<PerformanceObligationSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PerformanceObligationSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PerformanceObligationSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PerformanceObligationSnapshotReport(title, totals, counts, clock.now());
    }
}
