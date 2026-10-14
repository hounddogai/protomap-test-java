package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentSummaryReports {
    private CommitmentSummaryReports() {}

    public static CommitmentSummaryReport buildCommitmentSummaryReport(String title, List<CommitmentSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentSummaryReport(title, totals, counts, clock.now());
    }
}
