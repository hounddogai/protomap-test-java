package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotAssignmentReports {
    private TaxLotAssignmentReports() {}

    public static TaxLotAssignmentReport buildTaxLotAssignmentReport(String title, List<TaxLotAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxLotAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxLotAssignmentReport(title, totals, counts, clock.now());
    }
}
