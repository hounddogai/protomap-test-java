package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyReconciliationAuditReports {
    private LegacyReconciliationAuditReports() {}

    public static LegacyReconciliationAuditReport buildLegacyReconciliationAuditReport(String title, List<LegacyReconciliationAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyReconciliationAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyReconciliationAuditReport(title, totals, counts, clock.now());
    }
}
