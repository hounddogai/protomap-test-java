package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnManifestReports {
    private TaxReturnManifestReports() {}

    public static TaxReturnManifestReport buildTaxReturnManifestReport(String title, List<TaxReturnManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnManifestReport(title, totals, counts, clock.now());
    }
}
