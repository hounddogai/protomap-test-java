package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedPeriodCloseEstimateReports {
    private WeightedPeriodCloseEstimateReports() {}

    public static WeightedPeriodCloseEstimateReport buildWeightedPeriodCloseEstimateReport(String title, List<WeightedPeriodCloseEstimate> items, Clock clock) {
        Map<String, List<WeightedPeriodCloseEstimate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedPeriodCloseEstimate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedPeriodCloseEstimate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedPeriodCloseEstimateReport(title, totals, counts, clock.now());
    }
}
