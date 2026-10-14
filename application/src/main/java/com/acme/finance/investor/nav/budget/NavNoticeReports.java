package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class NavNoticeReports {
    private NavNoticeReports() {}

    public static NavNoticeReport buildNavNoticeReport(String title, List<NavNotice> items, Clock clock) {
        Map<String, List<NavNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<NavNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<NavNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new NavNoticeReport(title, totals, counts, clock.now());
    }
}
