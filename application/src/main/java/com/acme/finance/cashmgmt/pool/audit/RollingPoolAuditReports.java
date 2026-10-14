package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingPoolAuditReports {
    private RollingPoolAuditReports() {}

    public static RollingPoolAuditReport buildRollingPoolAuditReport(String title, List<RollingPoolAudit> items, Clock clock) {
        Map<String, List<RollingPoolAudit>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingPoolAudit>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingPoolAudit> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingPoolAuditReport(title, totals, counts, clock.now());
    }
}
