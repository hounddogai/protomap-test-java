package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.cashmgmt.sweep.forecast.SweepTemplate;
import com.acme.finance.cashmgmt.sweep.forecast.SweepTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedSweepForecastFromTemplateBridge {
    private WeightedSweepForecastFromTemplateBridge() {}

    public static Map<String, Double> summarizeSweepTemplatesForForecast(List<SweepTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedSweepForecast> deriveWeightedSweepForecastsFromTemplate(List<SweepTemplate> items) {
        List<WeightedSweepForecast> out = new ArrayList<>();
        for (SweepTemplate item : items) {
            WeightedSweepForecast derived = WeightedSweepForecasts.newWeightedSweepForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeWeightedSweepForecast(WeightedSweepForecast item) {
        return SweepTemplatePolicies.sweepTemplateWeight(3, true);
    }
}
