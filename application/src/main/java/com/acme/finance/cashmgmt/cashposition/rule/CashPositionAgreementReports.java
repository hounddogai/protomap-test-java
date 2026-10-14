package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionAgreementReports {
    private CashPositionAgreementReports() {}

    public static CashPositionAgreementReport buildCashPositionAgreementReport(String title, List<CashPositionAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionAgreementReport(title, totals, counts, clock.now());
    }
}
