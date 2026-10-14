package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackSubmissionOverrideReports {
    private FallbackSubmissionOverrideReports() {}

    public static FallbackSubmissionOverrideReport buildFallbackSubmissionOverrideReport(String title, List<FallbackSubmissionOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackSubmissionOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackSubmissionOverrideReport(title, totals, counts, clock.now());
    }
}
