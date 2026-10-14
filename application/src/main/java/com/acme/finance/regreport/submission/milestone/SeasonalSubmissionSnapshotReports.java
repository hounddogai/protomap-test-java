package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalSubmissionSnapshotReports {
    private SeasonalSubmissionSnapshotReports() {}

    public static SeasonalSubmissionSnapshotReport buildSeasonalSubmissionSnapshotReport(String title, List<SeasonalSubmissionSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalSubmissionSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalSubmissionSnapshotReport(title, totals, counts, clock.now());
    }
}
