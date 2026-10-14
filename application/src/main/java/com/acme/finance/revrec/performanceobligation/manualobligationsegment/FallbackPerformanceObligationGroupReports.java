package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackPerformanceObligationGroupReports {
    private FallbackPerformanceObligationGroupReports() {}

    public static FallbackPerformanceObligationGroupReport buildFallbackPerformanceObligationGroupReport(String title, List<FallbackPerformanceObligationGroup> items, Clock clock) {
        Map<String, List<FallbackPerformanceObligationGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackPerformanceObligationGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackPerformanceObligationGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackPerformanceObligationGroupReport(title, totals, counts, clock.now());
    }
}
