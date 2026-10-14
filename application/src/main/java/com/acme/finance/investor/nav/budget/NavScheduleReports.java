package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavScheduleReports {
    private NavScheduleReports() {}

    public static NavScheduleReport buildNavScheduleReport(String title, List<NavSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavScheduleReport(title, totals, counts, clock.now());
    }
}
