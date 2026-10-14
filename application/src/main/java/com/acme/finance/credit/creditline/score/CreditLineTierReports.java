package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineTierReports {
    private CreditLineTierReports() {}

    public static CreditLineTierReport buildCreditLineTierReport(String title, List<CreditLineTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineTierReport(title, totals, counts, clock.now());
    }
}
