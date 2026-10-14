package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredCashPositionAuditReports {
    private TieredCashPositionAuditReports() {}

    public static TieredCashPositionAuditReport buildTieredCashPositionAuditReport(String title, List<TieredCashPositionAudit> items, Clock clock) {
        Map<String, List<TieredCashPositionAudit>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredCashPositionAudit>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredCashPositionAudit> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredCashPositionAuditReport(title, totals, counts, clock.now());
    }
}
