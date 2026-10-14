package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyPerformanceObligationSegmentReports {
    private LegacyPerformanceObligationSegmentReports() {}

    public static LegacyPerformanceObligationSegmentReport buildLegacyPerformanceObligationSegmentReport(String title, List<LegacyPerformanceObligationSegment> items, Clock clock) {
        Map<String, List<LegacyPerformanceObligationSegment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyPerformanceObligationSegment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyPerformanceObligationSegment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyPerformanceObligationSegmentReport(title, totals, counts, clock.now());
    }
}
