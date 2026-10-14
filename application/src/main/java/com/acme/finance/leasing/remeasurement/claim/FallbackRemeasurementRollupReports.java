package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackRemeasurementRollupReports {
    private FallbackRemeasurementRollupReports() {}

    public static FallbackRemeasurementRollupReport buildFallbackRemeasurementRollupReport(String title, List<FallbackRemeasurementRollup> items, Clock clock) {
        Map<String, List<FallbackRemeasurementRollup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackRemeasurementRollup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackRemeasurementRollup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackRemeasurementRollupReport(title, totals, counts, clock.now());
    }
}
