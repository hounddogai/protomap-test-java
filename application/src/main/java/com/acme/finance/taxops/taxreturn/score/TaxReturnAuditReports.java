package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnAuditReports {
    private TaxReturnAuditReports() {}

    public static TaxReturnAuditReport buildTaxReturnAuditReport(String title, List<TaxReturnAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnAuditReport(title, totals, counts, clock.now());
    }
}
