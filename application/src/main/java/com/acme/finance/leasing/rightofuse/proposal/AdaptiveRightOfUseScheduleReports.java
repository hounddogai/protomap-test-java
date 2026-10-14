package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRightOfUseScheduleReports {
    private AdaptiveRightOfUseScheduleReports() {}

    public static AdaptiveRightOfUseScheduleReport buildAdaptiveRightOfUseScheduleReport(String title, List<AdaptiveRightOfUseSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveRightOfUseSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveRightOfUseScheduleReport(title, totals, counts, clock.now());
    }
}
