package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.revrec.contract.forecast.ContractForecast;
import com.acme.finance.revrec.contract.forecast.ContractReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationBundleFromForecastBridge {
    private PerformanceObligationBundleFromForecastBridge() {}

    public static Map<String, Double> summarizeContractForecastsForBundle(List<ContractForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationBundle> derivePerformanceObligationBundlesFromForecast(List<ContractForecast> items) {
        List<PerformanceObligationBundle> out = new ArrayList<>();
        for (ContractForecast item : items) {
            PerformanceObligationBundle derived = PerformanceObligationBundles.newPerformanceObligationBundle(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignPerformanceObligationBundle(PerformanceObligationBundle item) {
        return ContractReservationPolicies.classifyContractReservation(item.adjustedLoad());
    }
}
