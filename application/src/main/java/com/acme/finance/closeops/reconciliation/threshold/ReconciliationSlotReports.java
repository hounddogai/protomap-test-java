package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ReconciliationSlotReports {
    private ReconciliationSlotReports() {}

    public static ReconciliationSlotReport buildReconciliationSlotReport(String title, List<ReconciliationSlot> items, Clock clock) {
        Map<String, List<ReconciliationSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ReconciliationSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ReconciliationSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ReconciliationSlotReport(title, totals, counts, clock.now());
    }
}
