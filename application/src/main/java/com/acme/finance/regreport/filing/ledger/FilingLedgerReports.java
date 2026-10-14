package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingLedgerReports {
    private FilingLedgerReports() {}

    public static FilingLedgerReport buildFilingLedgerReport(String title, List<FilingLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingLedgerReport(title, totals, counts, clock.now());
    }
}
