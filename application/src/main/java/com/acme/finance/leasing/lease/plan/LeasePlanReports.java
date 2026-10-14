package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LeasePlanReports {
    private LeasePlanReports() {}

    public static LeasePlanReport buildLeasePlanReport(String title, List<LeasePlan> items, Clock clock) {
        Map<String, List<LeasePlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LeasePlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LeasePlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LeasePlanReport(title, totals, counts, clock.now());
    }
}
