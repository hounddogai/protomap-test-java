package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalLeaseScheduleReports {
    private GlobalLeaseScheduleReports() {}

    public static GlobalLeaseScheduleReport buildGlobalLeaseScheduleReport(String title, List<GlobalLeaseSchedule> items, Clock clock) {
        Map<String, List<GlobalLeaseSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalLeaseSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalLeaseSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalLeaseScheduleReport(title, totals, counts, clock.now());
    }
}
