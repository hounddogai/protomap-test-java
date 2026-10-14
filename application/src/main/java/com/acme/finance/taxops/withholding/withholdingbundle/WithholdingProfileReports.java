package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingProfileReports {
    private WithholdingProfileReports() {}

    public static WithholdingProfileReport buildWithholdingProfileReport(String title, List<WithholdingProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingProfileReport(title, totals, counts, clock.now());
    }
}
