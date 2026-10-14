package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAccrualTargetReports {
    private StrictAccrualTargetReports() {}

    public static StrictAccrualTargetReport buildStrictAccrualTargetReport(String title, List<StrictAccrualTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictAccrualTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictAccrualTargetReport(title, totals, counts, clock.now());
    }
}
