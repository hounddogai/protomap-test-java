package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultEliminationVarianceReports {
    private DefaultEliminationVarianceReports() {}

    public static DefaultEliminationVarianceReport buildDefaultEliminationVarianceReport(String title, List<DefaultEliminationVariance> items, Clock clock) {
        Map<String, List<DefaultEliminationVariance>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultEliminationVariance>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultEliminationVariance> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultEliminationVarianceReport(title, totals, counts, clock.now());
    }
}
