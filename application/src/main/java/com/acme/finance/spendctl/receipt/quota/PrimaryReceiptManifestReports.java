package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryReceiptManifestReports {
    private PrimaryReceiptManifestReports() {}

    public static PrimaryReceiptManifestReport buildPrimaryReceiptManifestReport(String title, List<PrimaryReceiptManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryReceiptManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryReceiptManifestReport(title, totals, counts, clock.now());
    }
}
