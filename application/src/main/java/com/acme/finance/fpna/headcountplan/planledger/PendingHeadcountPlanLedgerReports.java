package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingHeadcountPlanLedgerReports {
    private PendingHeadcountPlanLedgerReports() {}

    public static PendingHeadcountPlanLedgerReport buildPendingHeadcountPlanLedgerReport(String title, List<PendingHeadcountPlanLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingHeadcountPlanLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingHeadcountPlanLedgerReport(title, totals, counts, clock.now());
    }
}
