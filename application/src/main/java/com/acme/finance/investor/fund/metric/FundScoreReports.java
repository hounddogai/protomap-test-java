package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundScoreReports {
    private FundScoreReports() {}

    public static FundScoreReport buildFundScoreReport(String title, List<FundScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FundScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FundScoreReport(title, totals, counts, clock.now());
    }
}
