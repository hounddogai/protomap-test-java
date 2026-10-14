package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimarySweepRuleReports {
    private PrimarySweepRuleReports() {}

    public static PrimarySweepRuleReport buildPrimarySweepRuleReport(String title, List<PrimarySweepRule> items, Clock clock) {
        Map<String, List<PrimarySweepRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimarySweepRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimarySweepRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimarySweepRuleReport(title, totals, counts, clock.now());
    }
}
