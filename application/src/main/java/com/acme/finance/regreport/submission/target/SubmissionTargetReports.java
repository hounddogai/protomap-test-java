package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SubmissionTargetReports {
    private SubmissionTargetReports() {}

    public static SubmissionTargetReport buildSubmissionTargetReport(String title, List<SubmissionTarget> items, Clock clock) {
        Map<String, List<SubmissionTarget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SubmissionTarget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SubmissionTarget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SubmissionTargetReport(title, totals, counts, clock.now());
    }
}
