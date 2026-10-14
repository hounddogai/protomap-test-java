package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ConsolidationVarianceReports {
    private ConsolidationVarianceReports() {}

    public static ConsolidationVarianceReport buildConsolidationVarianceReport(String title, List<ConsolidationVariance> items, Clock clock) {
        Map<String, List<ConsolidationVariance>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ConsolidationVariance>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ConsolidationVariance> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ConsolidationVarianceReport(title, totals, counts, clock.now());
    }
}
