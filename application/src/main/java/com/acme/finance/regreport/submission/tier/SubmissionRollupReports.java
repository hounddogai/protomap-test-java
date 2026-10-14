package com.acme.finance.regreport.submission.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SubmissionRollupReports {
    private SubmissionRollupReports() {}

    public static SubmissionRollupReport buildSubmissionRollupReport(String title, List<SubmissionRollup> items, Clock clock) {
        Map<String, List<SubmissionRollup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SubmissionRollup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SubmissionRollup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SubmissionRollupReport(title, totals, counts, clock.now());
    }
}
