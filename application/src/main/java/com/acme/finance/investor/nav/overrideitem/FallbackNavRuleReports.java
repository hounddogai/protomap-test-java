package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackNavRuleReports {
    private FallbackNavRuleReports() {}

    public static FallbackNavRuleReport buildFallbackNavRuleReport(String title, List<FallbackNavRule> items, Clock clock) {
        Map<String, List<FallbackNavRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackNavRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackNavRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackNavRuleReport(title, totals, counts, clock.now());
    }
}
