package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundVarianceReports {
    private FundVarianceReports() {}

    public static FundVarianceReport buildFundVarianceReport(String title, List<FundVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FundVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FundVarianceReport(title, totals, counts, clock.now());
    }
}
