package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CapitalCallReviewReports {
    private CapitalCallReviewReports() {}

    public static CapitalCallReviewReport buildCapitalCallReviewReport(String title, List<CapitalCallReview> items, Clock clock) {
        Map<String, List<CapitalCallReview>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CapitalCallReview>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CapitalCallReview> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CapitalCallReviewReport(title, totals, counts, clock.now());
    }
}
