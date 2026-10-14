package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionPlanReports {
    private SubmissionPlanReports() {}

    public static SubmissionPlanReport buildSubmissionPlanReport(String title, List<SubmissionPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SubmissionPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SubmissionPlanReport(title, totals, counts, clock.now());
    }
}
