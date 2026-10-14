package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionAuditReports {
    private DistributionAuditReports() {}

    public static DistributionAuditReport buildDistributionAuditReport(String title, List<DistributionAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionAuditReport(title, totals, counts, clock.now());
    }
}
