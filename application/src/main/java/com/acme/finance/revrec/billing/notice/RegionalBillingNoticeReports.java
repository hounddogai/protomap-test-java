package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalBillingNoticeReports {
    private RegionalBillingNoticeReports() {}

    public static RegionalBillingNoticeReport buildRegionalBillingNoticeReport(String title, List<RegionalBillingNotice> items, Clock clock) {
        Map<String, List<RegionalBillingNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalBillingNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalBillingNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalBillingNoticeReport(title, totals, counts, clock.now());
    }
}
