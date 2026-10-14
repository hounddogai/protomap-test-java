package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LeaseManifestReports {
    private LeaseManifestReports() {}

    public static LeaseManifestReport buildLeaseManifestReport(String title, List<LeaseManifest> items, Clock clock) {
        Map<String, List<LeaseManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LeaseManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LeaseManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LeaseManifestReport(title, totals, counts, clock.now());
    }
}
