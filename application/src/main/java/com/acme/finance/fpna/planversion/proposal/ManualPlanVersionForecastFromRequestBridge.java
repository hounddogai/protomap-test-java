package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.fpna.allocation.request.AllocationRequest;
import com.acme.finance.fpna.allocation.request.AllocationRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPlanVersionForecastFromRequestBridge {
    private ManualPlanVersionForecastFromRequestBridge() {}

    public static Map<String, Double> summarizeAllocationRequestsForForecast(List<AllocationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPlanVersionForecast> deriveManualPlanVersionForecastsFromRequest(List<AllocationRequest> items) {
        List<ManualPlanVersionForecast> out = new ArrayList<>();
        for (AllocationRequest item : items) {
            ManualPlanVersionForecast derived = ManualPlanVersionForecasts.newManualPlanVersionForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeManualPlanVersionForecast(ManualPlanVersionForecast item) {
        return AllocationRequestPolicies.allocationRequestWeight(8, true);
    }
}
