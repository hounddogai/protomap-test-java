package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SweepBundleReports {
    private SweepBundleReports() {}

    public static SweepBundleReport buildSweepBundleReport(String title, List<SweepBundle> items, Clock clock) {
        Map<String, List<SweepBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SweepBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SweepBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SweepBundleReport(title, totals, counts, clock.now());
    }
}
