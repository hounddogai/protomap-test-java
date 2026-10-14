package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StatutoryReturnSnapshotReports {
    private StatutoryReturnSnapshotReports() {}

    public static StatutoryReturnSnapshotReport buildStatutoryReturnSnapshotReport(String title, List<StatutoryReturnSnapshot> items, Clock clock) {
        Map<String, List<StatutoryReturnSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StatutoryReturnSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StatutoryReturnSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StatutoryReturnSnapshotReport(title, totals, counts, clock.now());
    }
}
