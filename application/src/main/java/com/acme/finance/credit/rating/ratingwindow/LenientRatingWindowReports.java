package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientRatingWindowReports {
    private LenientRatingWindowReports() {}

    public static LenientRatingWindowReport buildLenientRatingWindowReport(String title, List<LenientRatingWindow> items, Clock clock) {
        Map<String, List<LenientRatingWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientRatingWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientRatingWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientRatingWindowReport(title, totals, counts, clock.now());
    }
}
