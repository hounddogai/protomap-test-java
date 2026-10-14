package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallNoticeReports {
    private CapitalCallNoticeReports() {}

    public static CapitalCallNoticeReport buildCapitalCallNoticeReport(String title, List<CapitalCallNotice> items, Clock clock) {
        Map<String, List<CapitalCallNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallNoticeReport(title, totals, counts, clock.now());
    }
}
