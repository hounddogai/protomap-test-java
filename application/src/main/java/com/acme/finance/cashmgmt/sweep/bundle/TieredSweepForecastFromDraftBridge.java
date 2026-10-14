package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.cashmgmt.forecast.forecastsegment.ManualForecastDraft;
import com.acme.finance.cashmgmt.forecast.forecastsegment.ManualForecastDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredSweepForecastFromDraftBridge {
    private TieredSweepForecastFromDraftBridge() {}

    public static Map<String, Double> summarizeManualForecastDraftsForForecast(List<ManualForecastDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualForecastDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredSweepForecast> deriveTieredSweepForecastsFromDraft(List<ManualForecastDraft> items) {
        List<TieredSweepForecast> out = new ArrayList<>();
        for (ManualForecastDraft item : items) {
            TieredSweepForecast derived = TieredSweepForecasts.newTieredSweepForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleTieredSweepForecast(TieredSweepForecast item) {
        return ManualForecastDraftPolicies.classifyManualForecastDraft(item.effectiveTotal());
    }
}
