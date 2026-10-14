package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalCapitalCallMappingReports {
    private GlobalCapitalCallMappingReports() {}

    public static GlobalCapitalCallMappingReport buildGlobalCapitalCallMappingReport(String title, List<GlobalCapitalCallMapping> items, Clock clock) {
        Map<String, List<GlobalCapitalCallMapping>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalCapitalCallMapping>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalCapitalCallMapping> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalCapitalCallMappingReport(title, totals, counts, clock.now());
    }
}
