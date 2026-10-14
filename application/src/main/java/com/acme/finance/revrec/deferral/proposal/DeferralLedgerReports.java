package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralLedgerReports {
    private DeferralLedgerReports() {}

    public static DeferralLedgerReport buildDeferralLedgerReport(String title, List<DeferralLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DeferralLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DeferralLedgerReport(title, totals, counts, clock.now());
    }
}
