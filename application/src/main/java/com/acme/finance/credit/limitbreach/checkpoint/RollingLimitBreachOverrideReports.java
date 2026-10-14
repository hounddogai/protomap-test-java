package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingLimitBreachOverrideReports {
    private RollingLimitBreachOverrideReports() {}

    public static RollingLimitBreachOverrideReport buildRollingLimitBreachOverrideReport(String title, List<RollingLimitBreachOverride> items, Clock clock) {
        Map<String, List<RollingLimitBreachOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingLimitBreachOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingLimitBreachOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingLimitBreachOverrideReport(title, totals, counts, clock.now());
    }
}
