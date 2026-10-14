package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseSummaryReports {
    private RightOfUseSummaryReports() {}

    public static RightOfUseSummaryReport buildRightOfUseSummaryReport(String title, List<RightOfUseSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RightOfUseSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RightOfUseSummaryReport(title, totals, counts, clock.now());
    }
}
