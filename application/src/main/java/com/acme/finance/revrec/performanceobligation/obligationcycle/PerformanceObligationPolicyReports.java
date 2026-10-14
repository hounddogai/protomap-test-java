package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerformanceObligationPolicyReports {
    private PerformanceObligationPolicyReports() {}

    public static PerformanceObligationPolicyReport buildPerformanceObligationPolicyReport(String title, List<PerformanceObligationPolicy> items, Clock clock) {
        Map<String, List<PerformanceObligationPolicy>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PerformanceObligationPolicy>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PerformanceObligationPolicy> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PerformanceObligationPolicyReport(title, totals, counts, clock.now());
    }
}
