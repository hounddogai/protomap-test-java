package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerformanceObligationEntryReports {
    private PerformanceObligationEntryReports() {}

    public static PerformanceObligationEntryReport buildPerformanceObligationEntryReport(String title, List<PerformanceObligationEntry> items, Clock clock) {
        Map<String, List<PerformanceObligationEntry>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PerformanceObligationEntry>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PerformanceObligationEntry> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PerformanceObligationEntryReport(title, totals, counts, clock.now());
    }
}
