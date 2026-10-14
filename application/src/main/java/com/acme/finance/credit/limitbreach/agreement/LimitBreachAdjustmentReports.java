package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachAdjustmentReports {
    private LimitBreachAdjustmentReports() {}

    public static LimitBreachAdjustmentReport buildLimitBreachAdjustmentReport(String title, List<LimitBreachAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachAdjustmentReport(title, totals, counts, clock.now());
    }
}
