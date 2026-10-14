package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RemeasurementBaselineReports {
    private RemeasurementBaselineReports() {}

    public static RemeasurementBaselineReport buildRemeasurementBaselineReport(String title, List<RemeasurementBaseline> items, Clock clock) {
        Map<String, List<RemeasurementBaseline>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RemeasurementBaseline>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RemeasurementBaseline> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RemeasurementBaselineReport(title, totals, counts, clock.now());
    }
}
