package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnNoticeReports {
    private TaxReturnNoticeReports() {}

    public static TaxReturnNoticeReport buildTaxReturnNoticeReport(String title, List<TaxReturnNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnNoticeReport(title, totals, counts, clock.now());
    }
}
