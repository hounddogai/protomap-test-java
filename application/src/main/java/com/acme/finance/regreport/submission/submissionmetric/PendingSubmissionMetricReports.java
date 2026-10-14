package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingSubmissionMetricReports {
    private PendingSubmissionMetricReports() {}

    public static PendingSubmissionMetricReport buildPendingSubmissionMetricReport(String title, List<PendingSubmissionMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingSubmissionMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingSubmissionMetricReport(title, totals, counts, clock.now());
    }
}
