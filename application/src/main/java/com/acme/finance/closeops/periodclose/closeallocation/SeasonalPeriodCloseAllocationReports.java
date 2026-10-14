package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SeasonalPeriodCloseAllocationReports {
    private SeasonalPeriodCloseAllocationReports() {}

    public static SeasonalPeriodCloseAllocationReport buildSeasonalPeriodCloseAllocationReport(String title, List<SeasonalPeriodCloseAllocation> items, Clock clock) {
        Map<String, List<SeasonalPeriodCloseAllocation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SeasonalPeriodCloseAllocation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SeasonalPeriodCloseAllocation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SeasonalPeriodCloseAllocationReport(title, totals, counts, clock.now());
    }
}
