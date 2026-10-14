package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DistributionPreferenceReports {
    private DistributionPreferenceReports() {}

    public static DistributionPreferenceReport buildDistributionPreferenceReport(String title, List<DistributionPreference> items, Clock clock) {
        Map<String, List<DistributionPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DistributionPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DistributionPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DistributionPreferenceReport(title, totals, counts, clock.now());
    }
}
