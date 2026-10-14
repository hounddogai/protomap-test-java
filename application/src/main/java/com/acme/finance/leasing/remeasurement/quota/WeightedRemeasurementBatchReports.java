package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedRemeasurementBatchReports {
    private WeightedRemeasurementBatchReports() {}

    public static WeightedRemeasurementBatchReport buildWeightedRemeasurementBatchReport(String title, List<WeightedRemeasurementBatch> items, Clock clock) {
        Map<String, List<WeightedRemeasurementBatch>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedRemeasurementBatch>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedRemeasurementBatch> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedRemeasurementBatchReport(title, totals, counts, clock.now());
    }
}
