package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ProvisionSnapshotReports {
    private ProvisionSnapshotReports() {}

    public static ProvisionSnapshotReport buildProvisionSnapshotReport(String title, List<ProvisionSnapshot> items, Clock clock) {
        Map<String, List<ProvisionSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ProvisionSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ProvisionSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ProvisionSnapshotReport(title, totals, counts, clock.now());
    }
}
