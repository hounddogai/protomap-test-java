package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultPolicyBreachForecastReports {
    private DefaultPolicyBreachForecastReports() {}

    public static DefaultPolicyBreachForecastReport buildDefaultPolicyBreachForecastReport(String title, List<DefaultPolicyBreachForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultPolicyBreachForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultPolicyBreachForecastReport(title, totals, counts, clock.now());
    }
}
