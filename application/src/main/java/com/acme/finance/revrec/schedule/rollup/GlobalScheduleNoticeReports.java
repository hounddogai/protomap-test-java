package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalScheduleNoticeReports {
    private GlobalScheduleNoticeReports() {}

    public static GlobalScheduleNoticeReport buildGlobalScheduleNoticeReport(String title, List<GlobalScheduleNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalScheduleNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalScheduleNoticeReport(title, totals, counts, clock.now());
    }
}
