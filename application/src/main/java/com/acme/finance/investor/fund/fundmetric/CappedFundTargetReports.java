package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedFundTargetReports {
    private CappedFundTargetReports() {}

    public static CappedFundTargetReport buildCappedFundTargetReport(String title, List<CappedFundTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedFundTarget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedFundTargetReport(title, totals, counts, clock.now());
    }
}
