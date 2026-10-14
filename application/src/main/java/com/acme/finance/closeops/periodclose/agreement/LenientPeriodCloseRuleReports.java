package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPeriodCloseRuleReports {
    private LenientPeriodCloseRuleReports() {}

    public static LenientPeriodCloseRuleReport buildLenientPeriodCloseRuleReport(String title, List<LenientPeriodCloseRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientPeriodCloseRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientPeriodCloseRuleReport(title, totals, counts, clock.now());
    }
}
