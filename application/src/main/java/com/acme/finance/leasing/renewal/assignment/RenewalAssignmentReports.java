package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RenewalAssignmentReports {
    private RenewalAssignmentReports() {}

    public static RenewalAssignmentReport buildRenewalAssignmentReport(String title, List<RenewalAssignment> items, Clock clock) {
        Map<String, List<RenewalAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RenewalAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RenewalAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RenewalAssignmentReport(title, totals, counts, clock.now());
    }
}
