package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.cashmgmt.forecast.target.LegacyForecastTemplate;
import com.acme.finance.cashmgmt.forecast.target.RollingForecastTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastBudgetFromTemplateBridge {
    private ForecastBudgetFromTemplateBridge() {}

    public static Map<String, Double> summarizeLegacyForecastTemplatesForBudget(List<LegacyForecastTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyForecastTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastBudget> deriveForecastBudgetsFromTemplate(List<LegacyForecastTemplate> items) {
        List<ForecastBudget> out = new ArrayList<>();
        for (LegacyForecastTemplate item : items) {
            ForecastBudget derived = ForecastBudgets.newForecastBudget(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleForecastBudget(ForecastBudget item) {
        return RollingForecastTargetPolicies.rollingForecastTargetBucket(item.weightedVolume());
    }
}
