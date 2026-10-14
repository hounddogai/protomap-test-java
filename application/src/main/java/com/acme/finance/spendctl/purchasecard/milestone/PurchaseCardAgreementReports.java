package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardAgreementReports {
    private PurchaseCardAgreementReports() {}

    public static PurchaseCardAgreementReport buildPurchaseCardAgreementReport(String title, List<PurchaseCardAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PurchaseCardAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PurchaseCardAgreementReport(title, totals, counts, clock.now());
    }
}
