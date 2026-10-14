package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientTemplateScheduleReports {
    private LenientTemplateScheduleReports() {}

    public static LenientTemplateScheduleReport buildLenientTemplateScheduleReport(String title, List<LenientTemplateSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientTemplateSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientTemplateScheduleReport(title, totals, counts, clock.now());
    }
}
