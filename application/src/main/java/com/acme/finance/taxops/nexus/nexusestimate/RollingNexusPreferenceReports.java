package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingNexusPreferenceReports {
    private RollingNexusPreferenceReports() {}

    public static RollingNexusPreferenceReport buildRollingNexusPreferenceReport(String title, List<RollingNexusPreference> items, Clock clock) {
        Map<String, List<RollingNexusPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingNexusPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingNexusPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingNexusPreferenceReport(title, totals, counts, clock.now());
    }
}
