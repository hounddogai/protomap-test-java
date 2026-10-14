package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackPolicyBreachRecordReports {
    private FallbackPolicyBreachRecordReports() {}

    public static FallbackPolicyBreachRecordReport buildFallbackPolicyBreachRecordReport(String title, List<FallbackPolicyBreachRecord> items, Clock clock) {
        Map<String, List<FallbackPolicyBreachRecord>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackPolicyBreachRecord>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackPolicyBreachRecord> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackPolicyBreachRecordReport(title, totals, counts, clock.now());
    }
}
