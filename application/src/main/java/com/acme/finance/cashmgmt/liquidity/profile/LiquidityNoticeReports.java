package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LiquidityNoticeReports {
    private LiquidityNoticeReports() {}

    public static LiquidityNoticeReport buildLiquidityNoticeReport(String title, List<LiquidityNotice> items, Clock clock) {
        Map<String, List<LiquidityNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LiquidityNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LiquidityNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LiquidityNoticeReport(title, totals, counts, clock.now());
    }
}
