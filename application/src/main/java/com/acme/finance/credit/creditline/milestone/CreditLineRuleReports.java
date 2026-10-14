package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineRuleReports {
    private CreditLineRuleReports() {}

    public static CreditLineRuleReport buildCreditLineRuleReport(String title, List<CreditLineRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineRuleReport(title, totals, counts, clock.now());
    }
}
