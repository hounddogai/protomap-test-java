package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientNavNoticeReports {
    private LenientNavNoticeReports() {}

    public static LenientNavNoticeReport buildLenientNavNoticeReport(String title, List<LenientNavNotice> items, Clock clock) {
        Map<String, List<LenientNavNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientNavNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientNavNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientNavNoticeReport(title, totals, counts, clock.now());
    }
}
