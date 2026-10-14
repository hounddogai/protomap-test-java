package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class NexusBudgetReports {
    private NexusBudgetReports() {}

    public static NexusBudgetReport buildNexusBudgetReport(String title, List<NexusBudget> items, Clock clock) {
        Map<String, List<NexusBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<NexusBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<NexusBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new NexusBudgetReport(title, totals, counts, clock.now());
    }
}
