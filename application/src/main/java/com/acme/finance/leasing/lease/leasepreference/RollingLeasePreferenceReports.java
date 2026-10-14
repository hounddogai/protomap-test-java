package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingLeasePreferenceReports {
    private RollingLeasePreferenceReports() {}

    public static RollingLeasePreferenceReport buildRollingLeasePreferenceReport(String title, List<RollingLeasePreference> items, Clock clock) {
        Map<String, List<RollingLeasePreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingLeasePreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingLeasePreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingLeasePreferenceReport(title, totals, counts, clock.now());
    }
}
