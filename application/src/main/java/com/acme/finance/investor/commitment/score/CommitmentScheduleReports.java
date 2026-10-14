package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentScheduleReports {
    private CommitmentScheduleReports() {}

    public static CommitmentScheduleReport buildCommitmentScheduleReport(String title, List<CommitmentSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CommitmentSchedule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CommitmentScheduleReport(title, totals, counts, clock.now());
    }
}
