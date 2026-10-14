package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerformanceObligationWindowReports {
    private PerformanceObligationWindowReports() {}

    public static PerformanceObligationWindowReport buildPerformanceObligationWindowReport(String title, List<PerformanceObligationWindow> items, Clock clock) {
        Map<String, List<PerformanceObligationWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PerformanceObligationWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PerformanceObligationWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PerformanceObligationWindowReport(title, totals, counts, clock.now());
    }
}
