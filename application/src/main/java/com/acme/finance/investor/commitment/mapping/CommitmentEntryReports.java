package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CommitmentEntryReports {
    private CommitmentEntryReports() {}

    public static CommitmentEntryReport buildCommitmentEntryReport(String title, List<CommitmentEntry> items, Clock clock) {
        Map<String, List<CommitmentEntry>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CommitmentEntry>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CommitmentEntry> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CommitmentEntryReport(title, totals, counts, clock.now());
    }
}
