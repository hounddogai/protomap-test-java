package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LeaseRecordReports {
    private LeaseRecordReports() {}

    public static LeaseRecordReport buildLeaseRecordReport(String title, List<LeaseRecord> items, Clock clock) {
        Map<String, List<LeaseRecord>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LeaseRecord>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LeaseRecord> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LeaseRecordReport(title, totals, counts, clock.now());
    }
}
