package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendAuditReports {
    private VendorSpendAuditReports() {}

    public static VendorSpendAuditReport buildVendorSpendAuditReport(String title, List<VendorSpendAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendAuditReport(title, totals, counts, clock.now());
    }
}
