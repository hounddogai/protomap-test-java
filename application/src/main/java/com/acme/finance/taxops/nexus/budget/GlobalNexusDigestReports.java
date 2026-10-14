package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalNexusDigestReports {
    private GlobalNexusDigestReports() {}

    public static GlobalNexusDigestReport buildGlobalNexusDigestReport(String title, List<GlobalNexusDigest> items, Clock clock) {
        Map<String, List<GlobalNexusDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalNexusDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalNexusDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalNexusDigestReport(title, totals, counts, clock.now());
    }
}
