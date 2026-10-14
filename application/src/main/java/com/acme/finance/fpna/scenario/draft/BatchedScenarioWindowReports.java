package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedScenarioWindowReports {
    private BatchedScenarioWindowReports() {}

    public static BatchedScenarioWindowReport buildBatchedScenarioWindowReport(String title, List<BatchedScenarioWindow> items, Clock clock) {
        Map<String, List<BatchedScenarioWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedScenarioWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedScenarioWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedScenarioWindowReport(title, totals, counts, clock.now());
    }
}
