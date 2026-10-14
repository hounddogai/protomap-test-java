package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictSubmissionAdjustmentReports {
    private StrictSubmissionAdjustmentReports() {}

    public static StrictSubmissionAdjustmentReport buildStrictSubmissionAdjustmentReport(String title, List<StrictSubmissionAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictSubmissionAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictSubmissionAdjustmentReport(title, totals, counts, clock.now());
    }
}
