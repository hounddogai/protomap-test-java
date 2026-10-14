package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictPoolOverrideReports {
    private StrictPoolOverrideReports() {}

    public static StrictPoolOverrideReport buildStrictPoolOverrideReport(String title, List<StrictPoolOverride> items, Clock clock) {
        Map<String, List<StrictPoolOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictPoolOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictPoolOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictPoolOverrideReport(title, totals, counts, clock.now());
    }
}
