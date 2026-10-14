package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseScheduleReports {
    private PeriodCloseScheduleReports() {}

    public static PeriodCloseScheduleReport buildPeriodCloseScheduleReport(String title, List<PeriodCloseSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseScheduleReport(title, totals, counts, clock.now());
    }
}
