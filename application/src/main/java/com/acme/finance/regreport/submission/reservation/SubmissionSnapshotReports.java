package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SubmissionSnapshotReports {
    private SubmissionSnapshotReports() {}

    public static SubmissionSnapshotReport buildSubmissionSnapshotReport(String title, List<SubmissionSnapshot> items, Clock clock) {
        Map<String, List<SubmissionSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SubmissionSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SubmissionSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SubmissionSnapshotReport(title, totals, counts, clock.now());
    }
}
