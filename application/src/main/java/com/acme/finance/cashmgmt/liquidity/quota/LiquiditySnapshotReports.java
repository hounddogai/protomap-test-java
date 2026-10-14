package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LiquiditySnapshotReports {
    private LiquiditySnapshotReports() {}

    public static LiquiditySnapshotReport buildLiquiditySnapshotReport(String title, List<LiquiditySnapshot> items, Clock clock) {
        Map<String, List<LiquiditySnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LiquiditySnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LiquiditySnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LiquiditySnapshotReport(title, totals, counts, clock.now());
    }
}
