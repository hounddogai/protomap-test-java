package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientSweepAssignmentReports {
    private LenientSweepAssignmentReports() {}

    public static LenientSweepAssignmentReport buildLenientSweepAssignmentReport(String title, List<LenientSweepAssignment> items, Clock clock) {
        Map<String, List<LenientSweepAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientSweepAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientSweepAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientSweepAssignmentReport(title, totals, counts, clock.now());
    }
}
