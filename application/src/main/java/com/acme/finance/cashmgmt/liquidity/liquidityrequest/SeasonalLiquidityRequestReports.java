package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SeasonalLiquidityRequestReports {
    private SeasonalLiquidityRequestReports() {}

    public static SeasonalLiquidityRequestReport buildSeasonalLiquidityRequestReport(String title, List<SeasonalLiquidityRequest> items, Clock clock) {
        Map<String, List<SeasonalLiquidityRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SeasonalLiquidityRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SeasonalLiquidityRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SeasonalLiquidityRequestReport(title, totals, counts, clock.now());
    }
}
