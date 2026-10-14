package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRightOfUseRequestReports {
    private ScheduledRightOfUseRequestReports() {}

    public static ScheduledRightOfUseRequestReport buildScheduledRightOfUseRequestReport(String title, List<ScheduledRightOfUseRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledRightOfUseRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledRightOfUseRequestReport(title, totals, counts, clock.now());
    }
}
