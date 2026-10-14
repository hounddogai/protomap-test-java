package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingTaxReturnRecordReports {
    private PendingTaxReturnRecordReports() {}

    public static PendingTaxReturnRecordReport buildPendingTaxReturnRecordReport(String title, List<PendingTaxReturnRecord> items, Clock clock) {
        Map<String, List<PendingTaxReturnRecord>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingTaxReturnRecord>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingTaxReturnRecord> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingTaxReturnRecordReport(title, totals, counts, clock.now());
    }
}
