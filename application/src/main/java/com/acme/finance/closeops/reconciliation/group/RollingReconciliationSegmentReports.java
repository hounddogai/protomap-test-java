package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingReconciliationSegmentReports {
    private RollingReconciliationSegmentReports() {}

    public static RollingReconciliationSegmentReport buildRollingReconciliationSegmentReport(String title, List<RollingReconciliationSegment> items, Clock clock) {
        Map<String, List<RollingReconciliationSegment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingReconciliationSegment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingReconciliationSegment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingReconciliationSegmentReport(title, totals, counts, clock.now());
    }
}
