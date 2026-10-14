package com.acme.finance.credit.rating.request;

import com.acme.finance.credit.limitbreach.estimate.DefaultLimitBreachQuotaPolicies;
import com.acme.finance.credit.limitbreach.estimate.LimitBreachMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingForecastFromMappingBridge {
    private RatingForecastFromMappingBridge() {}

    public static Map<String, Double> summarizeLimitBreachMappingsForForecast(List<LimitBreachMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RatingForecast> deriveRatingForecastsFromMapping(List<LimitBreachMapping> items) {
        List<RatingForecast> out = new ArrayList<>();
        for (LimitBreachMapping item : items) {
            RatingForecast derived = RatingForecasts.newRatingForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planRatingForecast(RatingForecast item) {
        return DefaultLimitBreachQuotaPolicies.defaultLimitBreachQuotaWeight(8, true);
    }
}
