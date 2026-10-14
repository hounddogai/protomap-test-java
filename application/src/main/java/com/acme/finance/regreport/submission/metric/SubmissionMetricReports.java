package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionMetricReports {
    private SubmissionMetricReports() {}

    public static SubmissionMetricReport buildSubmissionMetricReport(String title, List<SubmissionMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SubmissionMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SubmissionMetricReport(title, totals, counts, clock.now());
    }
}
