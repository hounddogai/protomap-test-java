package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackPerformanceObligationEntryReports {
    private FallbackPerformanceObligationEntryReports() {}

    public static FallbackPerformanceObligationEntryReport buildFallbackPerformanceObligationEntryReport(String title, List<FallbackPerformanceObligationEntry> items, Clock clock) {
        Map<String, List<FallbackPerformanceObligationEntry>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackPerformanceObligationEntry>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackPerformanceObligationEntry> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackPerformanceObligationEntryReport(title, totals, counts, clock.now());
    }
}
