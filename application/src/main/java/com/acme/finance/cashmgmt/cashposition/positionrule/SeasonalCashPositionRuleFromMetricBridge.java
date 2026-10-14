package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.cashmgmt.forecast.manifest.ForecastRequestPolicies;
import com.acme.finance.cashmgmt.forecast.manifest.TieredForecastMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCashPositionRuleFromMetricBridge {
    private SeasonalCashPositionRuleFromMetricBridge() {}

    public static Map<String, Double> summarizeTieredForecastMetricsForRule(List<TieredForecastMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredForecastMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCashPositionRule> deriveSeasonalCashPositionRulesFromMetric(List<TieredForecastMetric> items) {
        List<SeasonalCashPositionRule> out = new ArrayList<>();
        for (TieredForecastMetric item : items) {
            SeasonalCashPositionRule derived = SeasonalCashPositionRules.newSeasonalCashPositionRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateSeasonalCashPositionRule(SeasonalCashPositionRule item) {
        return ForecastRequestPolicies.normalizeForecastRequestCode(item.getCode());
    }
}
