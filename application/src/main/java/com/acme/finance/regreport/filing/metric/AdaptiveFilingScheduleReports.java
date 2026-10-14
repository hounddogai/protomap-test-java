package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveFilingScheduleReports {
    private AdaptiveFilingScheduleReports() {}

    public static AdaptiveFilingScheduleReport buildAdaptiveFilingScheduleReport(String title, List<AdaptiveFilingSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveFilingSchedule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveFilingScheduleReport(title, totals, counts, clock.now());
    }
}
