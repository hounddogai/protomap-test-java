package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingLimitBreachMilestoneReports {
    private RollingLimitBreachMilestoneReports() {}

    public static RollingLimitBreachMilestoneReport buildRollingLimitBreachMilestoneReport(String title, List<RollingLimitBreachMilestone> items, Clock clock) {
        Map<String, List<RollingLimitBreachMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingLimitBreachMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingLimitBreachMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingLimitBreachMilestoneReport(title, totals, counts, clock.now());
    }
}
