package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LiquidityLedgerReports {
    private LiquidityLedgerReports() {}

    public static LiquidityLedgerReport buildLiquidityLedgerReport(String title, List<LiquidityLedger> items, Clock clock) {
        Map<String, List<LiquidityLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LiquidityLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LiquidityLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LiquidityLedgerReport(title, totals, counts, clock.now());
    }
}
