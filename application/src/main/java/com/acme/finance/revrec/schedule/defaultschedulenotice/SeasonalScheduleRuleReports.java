package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalScheduleRuleReports {
    private SeasonalScheduleRuleReports() {}

    public static SeasonalScheduleRuleReport buildSeasonalScheduleRuleReport(String title, List<SeasonalScheduleRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalScheduleRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalScheduleRuleReport(title, totals, counts, clock.now());
    }
}
