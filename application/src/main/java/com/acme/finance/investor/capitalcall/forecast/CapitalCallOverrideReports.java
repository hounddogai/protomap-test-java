package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallOverrideReports {
    private CapitalCallOverrideReports() {}

    public static CapitalCallOverrideReport buildCapitalCallOverrideReport(String title, List<CapitalCallOverride> items, Clock clock) {
        Map<String, List<CapitalCallOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallOverrideReport(title, totals, counts, clock.now());
    }
}
