package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredSubmissionThresholdReports {
    private TieredSubmissionThresholdReports() {}

    public static TieredSubmissionThresholdReport buildTieredSubmissionThresholdReport(String title, List<TieredSubmissionThreshold> items, Clock clock) {
        Map<String, List<TieredSubmissionThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredSubmissionThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredSubmissionThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredSubmissionThresholdReport(title, totals, counts, clock.now());
    }
}
