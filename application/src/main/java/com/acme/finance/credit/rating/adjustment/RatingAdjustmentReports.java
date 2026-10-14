package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RatingAdjustmentReports {
    private RatingAdjustmentReports() {}

    public static RatingAdjustmentReport buildRatingAdjustmentReport(String title, List<RatingAdjustment> items, Clock clock) {
        Map<String, List<RatingAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RatingAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RatingAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RatingAdjustmentReport(title, totals, counts, clock.now());
    }
}
