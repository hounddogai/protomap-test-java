package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.fpna.planversion.threshold.PlanVersionNoticePolicies;
import com.acme.finance.fpna.planversion.threshold.PlanVersionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverForecastFromThresholdBridge {
    private DriverForecastFromThresholdBridge() {}

    public static Map<String, Double> summarizePlanVersionThresholdsForForecast(List<PlanVersionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DriverForecast> deriveDriverForecastsFromThreshold(List<PlanVersionThreshold> items) {
        List<DriverForecast> out = new ArrayList<>();
        for (PlanVersionThreshold item : items) {
            DriverForecast derived = DriverForecasts.newDriverForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeDriverForecast(DriverForecast item) {
        return PlanVersionNoticePolicies.normalizePlanVersionNoticeCode(item.getCode());
    }
}
