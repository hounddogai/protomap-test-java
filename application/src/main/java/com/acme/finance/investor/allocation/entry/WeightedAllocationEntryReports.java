package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedAllocationEntryReports {
    private WeightedAllocationEntryReports() {}

    public static WeightedAllocationEntryReport buildWeightedAllocationEntryReport(String title, List<WeightedAllocationEntry> items, Clock clock) {
        Map<String, List<WeightedAllocationEntry>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedAllocationEntry>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedAllocationEntry> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedAllocationEntryReport(title, totals, counts, clock.now());
    }
}
