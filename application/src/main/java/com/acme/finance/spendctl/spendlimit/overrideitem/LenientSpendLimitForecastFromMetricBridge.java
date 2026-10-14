package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.spendctl.spendlimit.budget.GlobalSpendLimitMetric;
import com.acme.finance.spendctl.spendlimit.budget.ScheduledSpendLimitMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientSpendLimitForecastFromMetricBridge {
    private LenientSpendLimitForecastFromMetricBridge() {}

    public static Map<String, Double> summarizeGlobalSpendLimitMetricsForForecast(List<GlobalSpendLimitMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSpendLimitMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LenientSpendLimitForecast> deriveLenientSpendLimitForecastsFromMetric(List<GlobalSpendLimitMetric> items) {
        List<LenientSpendLimitForecast> out = new ArrayList<>();
        for (GlobalSpendLimitMetric item : items) {
            LenientSpendLimitForecast derived = LenientSpendLimitForecasts.newLenientSpendLimitForecast(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyLenientSpendLimitForecast(LenientSpendLimitForecast item) {
        return ScheduledSpendLimitMetricPolicies.scheduledSpendLimitMetricBucket(item.measuredValue());
    }
}
