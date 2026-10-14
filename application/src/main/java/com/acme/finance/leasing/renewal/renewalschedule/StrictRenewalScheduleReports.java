package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictRenewalScheduleReports {
    private StrictRenewalScheduleReports() {}

    public static StrictRenewalScheduleReport buildStrictRenewalScheduleReport(String title, List<StrictRenewalSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictRenewalSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictRenewalScheduleReport(title, totals, counts, clock.now());
    }
}
