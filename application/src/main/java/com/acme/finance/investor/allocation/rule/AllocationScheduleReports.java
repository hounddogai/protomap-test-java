package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationScheduleReports {
    private AllocationScheduleReports() {}

    public static AllocationScheduleReport buildAllocationScheduleReport(String title, List<AllocationSchedule> items, Clock clock) {
        Map<String, List<AllocationSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationScheduleReport(title, totals, counts, clock.now());
    }
}
