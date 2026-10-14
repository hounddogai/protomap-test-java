package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineWindowReports {
    private CreditLineWindowReports() {}

    public static CreditLineWindowReport buildCreditLineWindowReport(String title, List<CreditLineWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineWindowReport(title, totals, counts, clock.now());
    }
}
