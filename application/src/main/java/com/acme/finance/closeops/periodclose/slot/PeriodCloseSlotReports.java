package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PeriodCloseSlotReports {
    private PeriodCloseSlotReports() {}

    public static PeriodCloseSlotReport buildPeriodCloseSlotReport(String title, List<PeriodCloseSlot> items, Clock clock) {
        Map<String, List<PeriodCloseSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PeriodCloseSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PeriodCloseSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PeriodCloseSlotReport(title, totals, counts, clock.now());
    }
}
