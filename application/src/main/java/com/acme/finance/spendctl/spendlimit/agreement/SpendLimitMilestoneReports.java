package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SpendLimitMilestoneReports {
    private SpendLimitMilestoneReports() {}

    public static SpendLimitMilestoneReport buildSpendLimitMilestoneReport(String title, List<SpendLimitMilestone> items, Clock clock) {
        Map<String, List<SpendLimitMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SpendLimitMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SpendLimitMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SpendLimitMilestoneReport(title, totals, counts, clock.now());
    }
}
