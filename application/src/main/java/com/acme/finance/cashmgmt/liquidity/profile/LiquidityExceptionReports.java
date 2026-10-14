package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LiquidityExceptionReports {
    private LiquidityExceptionReports() {}

    public static LiquidityExceptionReport buildLiquidityExceptionReport(String title, List<LiquidityException> items, Clock clock) {
        Map<String, List<LiquidityException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LiquidityException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LiquidityException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LiquidityExceptionReport(title, totals, counts, clock.now());
    }
}
