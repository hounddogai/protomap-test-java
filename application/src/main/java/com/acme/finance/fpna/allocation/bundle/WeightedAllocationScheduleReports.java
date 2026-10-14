package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedAllocationScheduleReports {
    private WeightedAllocationScheduleReports() {}

    public static WeightedAllocationScheduleReport buildWeightedAllocationScheduleReport(String title, List<WeightedAllocationSchedule> items, Clock clock) {
        Map<String, List<WeightedAllocationSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedAllocationSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedAllocationSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedAllocationScheduleReport(title, totals, counts, clock.now());
    }
}
