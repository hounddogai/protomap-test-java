package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentRecordReports {
    private CommitmentRecordReports() {}

    public static CommitmentRecordReport buildCommitmentRecordReport(String title, List<CommitmentRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentRecordReport(title, totals, counts, clock.now());
    }
}
