package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavLedgerReports {
    private NavLedgerReports() {}

    public static NavLedgerReport buildNavLedgerReport(String title, List<NavLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavLedgerReport(title, totals, counts, clock.now());
    }
}
