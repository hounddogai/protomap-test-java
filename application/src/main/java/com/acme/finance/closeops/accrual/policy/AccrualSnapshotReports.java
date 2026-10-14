package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AccrualSnapshotReports {
    private AccrualSnapshotReports() {}

    public static AccrualSnapshotReport buildAccrualSnapshotReport(String title, List<AccrualSnapshot> items, Clock clock) {
        Map<String, List<AccrualSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AccrualSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AccrualSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AccrualSnapshotReport(title, totals, counts, clock.now());
    }
}
