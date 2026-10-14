package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CommitmentDraftReports {
    private CommitmentDraftReports() {}

    public static CommitmentDraftReport buildCommitmentDraftReport(String title, List<CommitmentDraft> items, Clock clock) {
        Map<String, List<CommitmentDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CommitmentDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CommitmentDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CommitmentDraftReport(title, totals, counts, clock.now());
    }
}
