package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.revrec.schedule.globalschedulebatch.SeasonalScheduleMetric;
import com.acme.finance.revrec.schedule.globalschedulebatch.SeasonalScheduleMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDeferralForecastFromMetricBridge {
    private TieredDeferralForecastFromMetricBridge() {}

    public static Map<String, Double> summarizeSeasonalScheduleMetricsForForecast(List<SeasonalScheduleMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalScheduleMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDeferralForecast> deriveTieredDeferralForecastsFromMetric(List<SeasonalScheduleMetric> items) {
        List<TieredDeferralForecast> out = new ArrayList<>();
        for (SeasonalScheduleMetric item : items) {
            TieredDeferralForecast derived = TieredDeferralForecasts.newTieredDeferralForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectTieredDeferralForecast(TieredDeferralForecast item) {
        return SeasonalScheduleMetricPolicies.seasonalScheduleMetricWeight(6, true);
    }
}
