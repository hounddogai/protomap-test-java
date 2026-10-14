package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanBudgetReports {
    private HeadcountPlanBudgetReports() {}

    public static HeadcountPlanBudgetReport buildHeadcountPlanBudgetReport(String title, List<HeadcountPlanBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanBudgetReport(title, totals, counts, clock.now());
    }
}
