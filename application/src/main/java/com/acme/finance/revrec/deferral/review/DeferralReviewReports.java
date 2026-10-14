package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DeferralReviewReports {
    private DeferralReviewReports() {}

    public static DeferralReviewReport buildDeferralReviewReport(String title, List<DeferralReview> items, Clock clock) {
        Map<String, List<DeferralReview>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DeferralReview>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DeferralReview> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DeferralReviewReport(title, totals, counts, clock.now());
    }
}
