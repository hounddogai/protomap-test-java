package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultFilingVarianceReports {
    private DefaultFilingVarianceReports() {}

    public static DefaultFilingVarianceReport buildDefaultFilingVarianceReport(String title, List<DefaultFilingVariance> items, Clock clock) {
        Map<String, List<DefaultFilingVariance>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultFilingVariance>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultFilingVariance> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultFilingVarianceReport(title, totals, counts, clock.now());
    }
}
