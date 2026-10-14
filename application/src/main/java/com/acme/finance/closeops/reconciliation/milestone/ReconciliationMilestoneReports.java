package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ReconciliationMilestoneReports {
    private ReconciliationMilestoneReports() {}

    public static ReconciliationMilestoneReport buildReconciliationMilestoneReport(String title, List<ReconciliationMilestone> items, Clock clock) {
        Map<String, List<ReconciliationMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ReconciliationMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ReconciliationMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ReconciliationMilestoneReport(title, totals, counts, clock.now());
    }
}
