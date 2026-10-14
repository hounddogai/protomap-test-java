package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingDeferralAuditReports {
    private RollingDeferralAuditReports() {}

    public static RollingDeferralAuditReport buildRollingDeferralAuditReport(String title, List<RollingDeferralAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingDeferralAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingDeferralAuditReport(title, totals, counts, clock.now());
    }
}
