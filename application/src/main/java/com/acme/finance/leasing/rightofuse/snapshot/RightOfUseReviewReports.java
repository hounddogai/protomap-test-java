package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RightOfUseReviewReports {
    private RightOfUseReviewReports() {}

    public static RightOfUseReviewReport buildRightOfUseReviewReport(String title, List<RightOfUseReview> items, Clock clock) {
        Map<String, List<RightOfUseReview>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RightOfUseReview>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RightOfUseReview> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RightOfUseReviewReport(title, totals, counts, clock.now());
    }
}
