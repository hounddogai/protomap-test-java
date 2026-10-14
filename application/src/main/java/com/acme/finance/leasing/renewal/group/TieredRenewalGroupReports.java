package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredRenewalGroupReports {
    private TieredRenewalGroupReports() {}

    public static TieredRenewalGroupReport buildTieredRenewalGroupReport(String title, List<TieredRenewalGroup> items, Clock clock) {
        Map<String, List<TieredRenewalGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredRenewalGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredRenewalGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredRenewalGroupReport(title, totals, counts, clock.now());
    }
}
