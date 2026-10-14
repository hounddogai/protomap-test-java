package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCreditLineTargetReports {
    private GlobalCreditLineTargetReports() {}

    public static GlobalCreditLineTargetReport buildGlobalCreditLineTargetReport(String title, List<GlobalCreditLineTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalCreditLineTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalCreditLineTargetReport(title, totals, counts, clock.now());
    }
}
