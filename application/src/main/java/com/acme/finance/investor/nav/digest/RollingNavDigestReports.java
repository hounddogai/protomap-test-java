package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingNavDigestReports {
    private RollingNavDigestReports() {}

    public static RollingNavDigestReport buildRollingNavDigestReport(String title, List<RollingNavDigest> items, Clock clock) {
        Map<String, List<RollingNavDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingNavDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingNavDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingNavDigestReport(title, totals, counts, clock.now());
    }
}
