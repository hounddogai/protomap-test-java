package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredAllocationRollupReports {
    private TieredAllocationRollupReports() {}

    public static TieredAllocationRollupReport buildTieredAllocationRollupReport(String title, List<TieredAllocationRollup> items, Clock clock) {
        Map<String, List<TieredAllocationRollup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredAllocationRollup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredAllocationRollup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredAllocationRollupReport(title, totals, counts, clock.now());
    }
}
