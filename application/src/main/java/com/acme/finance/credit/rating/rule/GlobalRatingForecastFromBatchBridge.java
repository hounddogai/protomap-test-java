package com.acme.finance.credit.rating.rule;

import com.acme.finance.credit.covenant.notice.CovenantBatch;
import com.acme.finance.credit.covenant.notice.CovenantBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalRatingForecastFromBatchBridge {
    private GlobalRatingForecastFromBatchBridge() {}

    public static Map<String, Double> summarizeCovenantBatchesForForecast(List<CovenantBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalRatingForecast> deriveGlobalRatingForecastsFromBatch(List<CovenantBatch> items) {
        List<GlobalRatingForecast> out = new ArrayList<>();
        for (CovenantBatch item : items) {
            GlobalRatingForecast derived = GlobalRatingForecasts.newGlobalRatingForecast(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeGlobalRatingForecast(GlobalRatingForecast item) {
        return CovenantBatchPolicies.covenantBatchWeight(2, true);
    }
}
