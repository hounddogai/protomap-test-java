package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedCovenantBatchReports {
    private WeightedCovenantBatchReports() {}

    public static WeightedCovenantBatchReport buildWeightedCovenantBatchReport(String title, List<WeightedCovenantBatch> items, Clock clock) {
        Map<String, List<WeightedCovenantBatch>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedCovenantBatch>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedCovenantBatch> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedCovenantBatchReport(title, totals, counts, clock.now());
    }
}
