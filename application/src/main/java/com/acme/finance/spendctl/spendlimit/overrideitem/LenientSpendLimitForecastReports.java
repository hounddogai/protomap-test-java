package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientSpendLimitForecastReports {
    private LenientSpendLimitForecastReports() {}

    public static LenientSpendLimitForecastReport buildLenientSpendLimitForecastReport(String title, List<LenientSpendLimitForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientSpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientSpendLimitForecastReport(title, totals, counts, clock.now());
    }
}
