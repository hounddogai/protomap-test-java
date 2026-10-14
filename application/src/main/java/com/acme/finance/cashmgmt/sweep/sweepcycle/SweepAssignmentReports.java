package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SweepAssignmentReports {
    private SweepAssignmentReports() {}

    public static SweepAssignmentReport buildSweepAssignmentReport(String title, List<SweepAssignment> items, Clock clock) {
        Map<String, List<SweepAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SweepAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SweepAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SweepAssignmentReport(title, totals, counts, clock.now());
    }
}
