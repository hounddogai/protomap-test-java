package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualWithholdingDigestReports {
    private ManualWithholdingDigestReports() {}

    public static ManualWithholdingDigestReport buildManualWithholdingDigestReport(String title, List<ManualWithholdingDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualWithholdingDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualWithholdingDigestReport(title, totals, counts, clock.now());
    }
}
