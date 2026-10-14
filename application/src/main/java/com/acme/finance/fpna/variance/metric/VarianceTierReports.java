package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VarianceTierReports {
    private VarianceTierReports() {}

    public static VarianceTierReport buildVarianceTierReport(String title, List<VarianceTier> items, Clock clock) {
        Map<String, List<VarianceTier>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VarianceTier>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VarianceTier> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VarianceTierReport(title, totals, counts, clock.now());
    }
}
