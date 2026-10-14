package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingProvisionAssignmentReports {
    private RollingProvisionAssignmentReports() {}

    public static RollingProvisionAssignmentReport buildRollingProvisionAssignmentReport(String title, List<RollingProvisionAssignment> items, Clock clock) {
        Map<String, List<RollingProvisionAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingProvisionAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingProvisionAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingProvisionAssignmentReport(title, totals, counts, clock.now());
    }
}
