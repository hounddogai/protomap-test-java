package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultCommitmentAuditReports {
    private DefaultCommitmentAuditReports() {}

    public static DefaultCommitmentAuditReport buildDefaultCommitmentAuditReport(String title, List<DefaultCommitmentAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultCommitmentAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultCommitmentAuditReport(title, totals, counts, clock.now());
    }
}
