package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentMetricReports {
    private CommitmentMetricReports() {}

    public static CommitmentMetricReport buildCommitmentMetricReport(String title, List<CommitmentMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentMetricReport(title, totals, counts, clock.now());
    }
}
