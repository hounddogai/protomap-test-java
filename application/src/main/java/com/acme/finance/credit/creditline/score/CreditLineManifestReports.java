package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineManifestReports {
    private CreditLineManifestReports() {}

    public static CreditLineManifestReport buildCreditLineManifestReport(String title, List<CreditLineManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineManifestReport(title, totals, counts, clock.now());
    }
}
