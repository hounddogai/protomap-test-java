package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCashPositionRuleReports {
    private LenientCashPositionRuleReports() {}

    public static LenientCashPositionRuleReport buildLenientCashPositionRuleReport(String title, List<LenientCashPositionRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientCashPositionRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientCashPositionRuleReport(title, totals, counts, clock.now());
    }
}
