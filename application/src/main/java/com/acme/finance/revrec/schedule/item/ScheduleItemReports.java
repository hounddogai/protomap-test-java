package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduleItemReports {
    private ScheduleItemReports() {}

    public static ScheduleItemReport buildScheduleItemReport(String title, List<ScheduleItem> items, Clock clock) {
        Map<String, List<ScheduleItem>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduleItem>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduleItem> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduleItemReport(title, totals, counts, clock.now());
    }
}
