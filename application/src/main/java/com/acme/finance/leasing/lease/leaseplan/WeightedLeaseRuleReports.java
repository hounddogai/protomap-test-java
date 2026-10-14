package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedLeaseRuleReports {
    private WeightedLeaseRuleReports() {}

    public static WeightedLeaseRuleReport buildWeightedLeaseRuleReport(String title, List<WeightedLeaseRule> items, Clock clock) {
        Map<String, List<WeightedLeaseRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedLeaseRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedLeaseRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedLeaseRuleReport(title, totals, counts, clock.now());
    }
}
