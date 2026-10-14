package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CashPositionMetricReports {
    private CashPositionMetricReports() {}

    public static CashPositionMetricReport buildCashPositionMetricReport(String title, List<CashPositionMetric> items, Clock clock) {
        Map<String, List<CashPositionMetric>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CashPositionMetric>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CashPositionMetric> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CashPositionMetricReport(title, totals, counts, clock.now());
    }
}
