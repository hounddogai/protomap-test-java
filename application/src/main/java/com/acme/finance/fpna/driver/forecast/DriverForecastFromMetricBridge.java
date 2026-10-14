package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.fpna.headcountplan.ledger.HeadcountPlanMetric;
import com.acme.finance.fpna.headcountplan.ledger.RegionalHeadcountPlanLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverForecastFromMetricBridge {
    private DriverForecastFromMetricBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanMetricsForForecast(List<HeadcountPlanMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DriverForecast> deriveDriverForecastsFromMetric(List<HeadcountPlanMetric> items) {
        List<DriverForecast> out = new ArrayList<>();
        for (HeadcountPlanMetric item : items) {
            DriverForecast derived = DriverForecasts.newDriverForecast(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceDriverForecast(DriverForecast item) {
        return RegionalHeadcountPlanLedgerPolicies.regionalHeadcountPlanLedgerBucket(item.weightedLoad());
    }
}
