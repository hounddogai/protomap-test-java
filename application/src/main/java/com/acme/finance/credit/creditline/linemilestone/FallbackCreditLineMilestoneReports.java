package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCreditLineMilestoneReports {
    private FallbackCreditLineMilestoneReports() {}

    public static FallbackCreditLineMilestoneReport buildFallbackCreditLineMilestoneReport(String title, List<FallbackCreditLineMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackCreditLineMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackCreditLineMilestoneReport(title, totals, counts, clock.now());
    }
}
