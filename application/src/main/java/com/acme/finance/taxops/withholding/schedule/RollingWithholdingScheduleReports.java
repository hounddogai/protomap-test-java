package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingWithholdingScheduleReports {
    private RollingWithholdingScheduleReports() {}

    public static RollingWithholdingScheduleReport buildRollingWithholdingScheduleReport(String title, List<RollingWithholdingSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingWithholdingSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingWithholdingScheduleReport(title, totals, counts, clock.now());
    }
}
