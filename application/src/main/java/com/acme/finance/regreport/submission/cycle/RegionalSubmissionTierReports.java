package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalSubmissionTierReports {
    private RegionalSubmissionTierReports() {}

    public static RegionalSubmissionTierReport buildRegionalSubmissionTierReport(String title, List<RegionalSubmissionTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalSubmissionTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalSubmissionTierReport(title, totals, counts, clock.now());
    }
}
