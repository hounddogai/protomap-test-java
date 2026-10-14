package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CommitmentProfileReports {
    private CommitmentProfileReports() {}

    public static CommitmentProfileReport buildCommitmentProfileReport(String title, List<CommitmentProfile> items, Clock clock) {
        Map<String, List<CommitmentProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CommitmentProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CommitmentProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CommitmentProfileReport(title, totals, counts, clock.now());
    }
}
