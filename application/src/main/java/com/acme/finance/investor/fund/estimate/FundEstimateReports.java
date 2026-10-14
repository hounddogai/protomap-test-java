package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundEstimateReports {
    private FundEstimateReports() {}

    public static FundEstimateReport buildFundEstimateReport(String title, List<FundEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FundEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FundEstimateReport(title, totals, counts, clock.now());
    }
}
