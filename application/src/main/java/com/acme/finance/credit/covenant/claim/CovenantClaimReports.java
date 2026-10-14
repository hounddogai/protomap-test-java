package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantClaimReports {
    private CovenantClaimReports() {}

    public static CovenantClaimReport buildCovenantClaimReport(String title, List<CovenantClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CovenantClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CovenantClaimReport(title, totals, counts, clock.now());
    }
}
