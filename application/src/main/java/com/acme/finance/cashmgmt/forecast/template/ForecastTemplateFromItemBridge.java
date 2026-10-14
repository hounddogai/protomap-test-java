package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.cashmgmt.forecast.policy.ForecastPolicyPolicies;
import com.acme.finance.cashmgmt.forecast.policy.PrimaryForecastItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastTemplateFromItemBridge {
    private ForecastTemplateFromItemBridge() {}

    public static Map<String, Double> summarizePrimaryForecastItemsForTemplate(List<PrimaryForecastItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryForecastItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastTemplate> deriveForecastTemplatesFromItem(List<PrimaryForecastItem> items) {
        List<ForecastTemplate> out = new ArrayList<>();
        for (PrimaryForecastItem item : items) {
            ForecastTemplate derived = ForecastTemplates.newForecastTemplate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeForecastTemplate(ForecastTemplate item) {
        return ForecastPolicyPolicies.classifyForecastPolicy(item.projectedVolume());
    }
}
