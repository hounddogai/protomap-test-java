package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendLedgerReports {
    private VendorSpendLedgerReports() {}

    public static VendorSpendLedgerReport buildVendorSpendLedgerReport(String title, List<VendorSpendLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendLedgerReport(title, totals, counts, clock.now());
    }
}
