package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.credit.exposure.forecast.CappedExposureForecast;
import com.acme.finance.credit.exposure.forecast.ExposureEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultLimitBreachQuotaFromForecastBridge {
    private DefaultLimitBreachQuotaFromForecastBridge() {}

    public static Map<String, Double> summarizeCappedExposureForecastsForQuota(List<CappedExposureForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedExposureForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultLimitBreachQuota> deriveDefaultLimitBreachQuotasFromForecast(List<CappedExposureForecast> items) {
        List<DefaultLimitBreachQuota> out = new ArrayList<>();
        for (CappedExposureForecast item : items) {
            DefaultLimitBreachQuota derived = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeDefaultLimitBreachQuota(DefaultLimitBreachQuota item) {
        return ExposureEntryPolicies.exposureEntryWeight(4, true);
    }
}
