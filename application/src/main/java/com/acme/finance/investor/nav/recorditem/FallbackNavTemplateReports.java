package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackNavTemplateReports {
    private FallbackNavTemplateReports() {}

    public static FallbackNavTemplateReport buildFallbackNavTemplateReport(String title, List<FallbackNavTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackNavTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackNavTemplateReport(title, totals, counts, clock.now());
    }
}
