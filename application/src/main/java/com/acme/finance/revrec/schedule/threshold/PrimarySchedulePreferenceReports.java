package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySchedulePreferenceReports {
    private PrimarySchedulePreferenceReports() {}

    public static PrimarySchedulePreferenceReport buildPrimarySchedulePreferenceReport(String title, List<PrimarySchedulePreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimarySchedulePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimarySchedulePreferenceReport(title, totals, counts, clock.now());
    }
}
