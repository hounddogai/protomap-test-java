package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class EliminationEstimateReports {
    private EliminationEstimateReports() {}

    public static EliminationEstimateReport buildEliminationEstimateReport(String title, List<EliminationEstimate> items, Clock clock) {
        Map<String, List<EliminationEstimate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<EliminationEstimate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<EliminationEstimate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new EliminationEstimateReport(title, totals, counts, clock.now());
    }
}
