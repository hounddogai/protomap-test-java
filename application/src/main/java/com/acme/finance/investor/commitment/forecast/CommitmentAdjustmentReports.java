package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentAdjustmentReports {
    private CommitmentAdjustmentReports() {}

    public static CommitmentAdjustmentReport buildCommitmentAdjustmentReport(String title, List<CommitmentAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentAdjustmentReport(title, totals, counts, clock.now());
    }
}
