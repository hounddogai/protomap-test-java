package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallMetricReports {
    private CapitalCallMetricReports() {}

    public static CapitalCallMetricReport buildCapitalCallMetricReport(String title, List<CapitalCallMetric> items, Clock clock) {
        Map<String, List<CapitalCallMetric>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallMetric>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallMetric> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallMetricReport(title, totals, counts, clock.now());
    }
}
