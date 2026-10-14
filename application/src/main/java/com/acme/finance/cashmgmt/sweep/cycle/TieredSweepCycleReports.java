package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredSweepCycleReports {
    private TieredSweepCycleReports() {}

    public static TieredSweepCycleReport buildTieredSweepCycleReport(String title, List<TieredSweepCycle> items, Clock clock) {
        Map<String, List<TieredSweepCycle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredSweepCycle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredSweepCycle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredSweepCycleReport(title, totals, counts, clock.now());
    }
}
