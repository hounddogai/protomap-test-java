package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnAdjustmentReports {
    private TaxReturnAdjustmentReports() {}

    public static TaxReturnAdjustmentReport buildTaxReturnAdjustmentReport(String title, List<TaxReturnAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnAdjustmentReport(title, totals, counts, clock.now());
    }
}
