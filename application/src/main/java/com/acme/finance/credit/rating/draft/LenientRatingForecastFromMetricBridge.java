package com.acme.finance.credit.rating.draft;

import com.acme.finance.credit.rating.metric.PendingRatingMetric;
import com.acme.finance.credit.rating.metric.PendingRatingMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRatingForecastFromMetricBridge {
    private LenientRatingForecastFromMetricBridge() {}

    public static Map<String, Double> summarizePendingRatingMetricsForForecast(List<PendingRatingMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRatingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRatingForecast> deriveLenientRatingForecastsFromMetric(List<PendingRatingMetric> items) {
        List<LenientRatingForecast> out = new ArrayList<>();
        for (PendingRatingMetric item : items) {
            LenientRatingForecast derived = LenientRatingForecasts.newLenientRatingForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyLenientRatingForecast(LenientRatingForecast item) {
        return PendingRatingMetricPolicies.pendingRatingMetricWeight(6, true);
    }
}
