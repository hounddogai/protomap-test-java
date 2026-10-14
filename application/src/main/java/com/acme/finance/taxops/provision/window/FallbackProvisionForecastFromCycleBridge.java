package com.acme.finance.taxops.provision.window;

import com.acme.finance.taxops.provision.profile.PendingProvisionCycle;
import com.acme.finance.taxops.provision.profile.PendingProvisionCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackProvisionForecastFromCycleBridge {
    private FallbackProvisionForecastFromCycleBridge() {}

    public static Map<String, Double> summarizePendingProvisionCyclesForForecast(List<PendingProvisionCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingProvisionCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackProvisionForecast> deriveFallbackProvisionForecastsFromCycle(List<PendingProvisionCycle> items) {
        List<FallbackProvisionForecast> out = new ArrayList<>();
        for (PendingProvisionCycle item : items) {
            FallbackProvisionForecast derived = FallbackProvisionForecasts.newFallbackProvisionForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateFallbackProvisionForecast(FallbackProvisionForecast item) {
        return PendingProvisionCyclePolicies.pendingProvisionCycleWeight(6, true);
    }
}
