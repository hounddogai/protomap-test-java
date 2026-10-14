package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotEntryReports {
    private TaxLotEntryReports() {}

    public static TaxLotEntryReport buildTaxLotEntryReport(String title, List<TaxLotEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxLotEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxLotEntryReport(title, totals, counts, clock.now());
    }
}
