package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseAgreementReports {
    private LeaseAgreementReports() {}

    public static LeaseAgreementReport buildLeaseAgreementReport(String title, List<LeaseAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseAgreementReport(title, totals, counts, clock.now());
    }
}
