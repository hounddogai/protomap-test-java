package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingJournalAgreementReports {
    private RollingJournalAgreementReports() {}

    public static RollingJournalAgreementReport buildRollingJournalAgreementReport(String title, List<RollingJournalAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingJournalAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingJournalAgreementReport(title, totals, counts, clock.now());
    }
}
