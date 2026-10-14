package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionCheckpointReports {
    private SubmissionCheckpointReports() {}

    public static SubmissionCheckpointReport buildSubmissionCheckpointReport(String title, List<SubmissionCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SubmissionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SubmissionCheckpointReport(title, totals, counts, clock.now());
    }
}
