package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PeriodClosePolicyReports {
    private PeriodClosePolicyReports() {}

    public static PeriodClosePolicyReport buildPeriodClosePolicyReport(String title, List<PeriodClosePolicy> items, Clock clock) {
        Map<String, List<PeriodClosePolicy>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PeriodClosePolicy>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PeriodClosePolicy> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PeriodClosePolicyReport(title, totals, counts, clock.now());
    }
}
