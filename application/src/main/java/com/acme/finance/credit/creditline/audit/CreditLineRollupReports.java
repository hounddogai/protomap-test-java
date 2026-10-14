package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineRollupReports {
    private CreditLineRollupReports() {}

    public static CreditLineRollupReport buildCreditLineRollupReport(String title, List<CreditLineRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineRollupReport(title, totals, counts, clock.now());
    }
}
