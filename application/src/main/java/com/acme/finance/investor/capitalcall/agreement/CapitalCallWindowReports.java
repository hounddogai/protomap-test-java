package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallWindowReports {
    private CapitalCallWindowReports() {}

    public static CapitalCallWindowReport buildCapitalCallWindowReport(String title, List<CapitalCallWindow> items, Clock clock) {
        Map<String, List<CapitalCallWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallWindowReport(title, totals, counts, clock.now());
    }
}
