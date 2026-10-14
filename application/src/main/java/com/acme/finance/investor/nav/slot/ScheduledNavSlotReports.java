package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduledNavSlotReports {
    private ScheduledNavSlotReports() {}

    public static ScheduledNavSlotReport buildScheduledNavSlotReport(String title, List<ScheduledNavSlot> items, Clock clock) {
        Map<String, List<ScheduledNavSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduledNavSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduledNavSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduledNavSlotReport(title, totals, counts, clock.now());
    }
}
