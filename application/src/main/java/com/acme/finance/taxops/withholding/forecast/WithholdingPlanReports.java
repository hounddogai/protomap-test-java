package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingPlanReports {
    private WithholdingPlanReports() {}

    public static WithholdingPlanReport buildWithholdingPlanReport(String title, List<WithholdingPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingPlanReport(title, totals, counts, clock.now());
    }
}
