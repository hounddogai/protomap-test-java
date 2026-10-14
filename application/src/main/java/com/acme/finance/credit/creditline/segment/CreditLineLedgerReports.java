package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineLedgerReports {
    private CreditLineLedgerReports() {}

    public static CreditLineLedgerReport buildCreditLineLedgerReport(String title, List<CreditLineLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineLedgerReport(title, totals, counts, clock.now());
    }
}
