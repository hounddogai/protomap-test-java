package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class NavWindowReports {
    private NavWindowReports() {}

    public static NavWindowReport buildNavWindowReport(String title, List<NavWindow> items, Clock clock) {
        Map<String, List<NavWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<NavWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<NavWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new NavWindowReport(title, totals, counts, clock.now());
    }
}
