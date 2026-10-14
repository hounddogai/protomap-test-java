package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.cashmgmt.forecast.segment.ForecastEstimate;
import com.acme.finance.cashmgmt.forecast.segment.ForecastSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastRollupFromEstimateBridge {
    private ForecastRollupFromEstimateBridge() {}

    public static Map<String, Double> summarizeForecastEstimatesForRollup(List<ForecastEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastRollup> deriveForecastRollupsFromEstimate(List<ForecastEstimate> items) {
        List<ForecastRollup> out = new ArrayList<>();
        for (ForecastEstimate item : items) {
            ForecastRollup derived = ForecastRollups.newForecastRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileForecastRollup(ForecastRollup item) {
        return ForecastSegmentPolicies.forecastSegmentWeight(4, true);
    }
}
