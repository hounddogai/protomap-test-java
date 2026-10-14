package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnAssignmentReports {
    private TaxReturnAssignmentReports() {}

    public static TaxReturnAssignmentReport buildTaxReturnAssignmentReport(String title, List<TaxReturnAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnAssignmentReport(title, totals, counts, clock.now());
    }
}
