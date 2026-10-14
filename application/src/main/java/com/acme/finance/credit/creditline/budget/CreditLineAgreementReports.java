package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineAgreementReports {
    private CreditLineAgreementReports() {}

    public static CreditLineAgreementReport buildCreditLineAgreementReport(String title, List<CreditLineAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineAgreementReport(title, totals, counts, clock.now());
    }
}
