package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientCapitalCallThresholdReports {
    private LenientCapitalCallThresholdReports() {}

    public static LenientCapitalCallThresholdReport buildLenientCapitalCallThresholdReport(String title, List<LenientCapitalCallThreshold> items, Clock clock) {
        Map<String, List<LenientCapitalCallThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientCapitalCallThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientCapitalCallThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientCapitalCallThresholdReport(title, totals, counts, clock.now());
    }
}
