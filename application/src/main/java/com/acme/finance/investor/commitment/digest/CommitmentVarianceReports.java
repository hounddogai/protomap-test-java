package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentVarianceReports {
    private CommitmentVarianceReports() {}

    public static CommitmentVarianceReport buildCommitmentVarianceReport(String title, List<CommitmentVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentVarianceReport(title, totals, counts, clock.now());
    }
}
