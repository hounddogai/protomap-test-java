package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.fpna.variance.variancedraft.CappedVarianceMetricPolicies;
import com.acme.finance.fpna.variance.variancedraft.FallbackVarianceDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioForecastFromDraftBridge {
    private ScenarioForecastFromDraftBridge() {}

    public static Map<String, Double> summarizeFallbackVarianceDraftsForForecast(List<FallbackVarianceDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackVarianceDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioForecast> deriveScenarioForecastsFromDraft(List<FallbackVarianceDraft> items) {
        List<ScenarioForecast> out = new ArrayList<>();
        for (FallbackVarianceDraft item : items) {
            ScenarioForecast derived = ScenarioForecasts.newScenarioForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeScenarioForecast(ScenarioForecast item) {
        return CappedVarianceMetricPolicies.classifyCappedVarianceMetric(item.weightedTotal());
    }
}
