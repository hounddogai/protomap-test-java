package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalScheduleNoticeReports {
    private SeasonalScheduleNoticeReports() {}

    public static SeasonalScheduleNoticeReport buildSeasonalScheduleNoticeReport(String title, List<SeasonalScheduleNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalScheduleNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalScheduleNoticeReport(title, totals, counts, clock.now());
    }
}
