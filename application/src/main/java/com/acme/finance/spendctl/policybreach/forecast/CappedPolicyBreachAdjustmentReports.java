package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedPolicyBreachAdjustmentReports {
    private CappedPolicyBreachAdjustmentReports() {}

    public static CappedPolicyBreachAdjustmentReport buildCappedPolicyBreachAdjustmentReport(String title, List<CappedPolicyBreachAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedPolicyBreachAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedPolicyBreachAdjustmentReport(title, totals, counts, clock.now());
    }
}
