package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptivePeriodCloseScoreReports {
    private AdaptivePeriodCloseScoreReports() {}

    public static AdaptivePeriodCloseScoreReport buildAdaptivePeriodCloseScoreReport(String title, List<AdaptivePeriodCloseScore> items, Clock clock) {
        Map<String, List<AdaptivePeriodCloseScore>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptivePeriodCloseScore>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptivePeriodCloseScore> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptivePeriodCloseScoreReport(title, totals, counts, clock.now());
    }
}
