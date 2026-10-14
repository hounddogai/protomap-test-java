package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionVarianceReports {
    private SubmissionVarianceReports() {}

    public static SubmissionVarianceReport buildSubmissionVarianceReport(String title, List<SubmissionVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SubmissionVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SubmissionVarianceReport(title, totals, counts, clock.now());
    }
}
