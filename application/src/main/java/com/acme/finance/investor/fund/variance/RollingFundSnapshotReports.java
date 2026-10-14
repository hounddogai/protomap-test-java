package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingFundSnapshotReports {
    private RollingFundSnapshotReports() {}

    public static RollingFundSnapshotReport buildRollingFundSnapshotReport(String title, List<RollingFundSnapshot> items, Clock clock) {
        Map<String, List<RollingFundSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingFundSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingFundSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingFundSnapshotReport(title, totals, counts, clock.now());
    }
}
