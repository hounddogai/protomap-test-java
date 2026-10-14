package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledReceiptAgreementReports {
    private ScheduledReceiptAgreementReports() {}

    public static ScheduledReceiptAgreementReport buildScheduledReceiptAgreementReport(String title, List<ScheduledReceiptAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledReceiptAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledReceiptAgreementReport(title, totals, counts, clock.now());
    }
}
