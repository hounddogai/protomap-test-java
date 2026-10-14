package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.fpna.driver.plan.FallbackDriverTargetPolicies;
import com.acme.finance.fpna.driver.plan.TieredDriverForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedDriverCycleFromForecastBridge {
    private BatchedDriverCycleFromForecastBridge() {}

    public static Map<String, Double> summarizeTieredDriverForecastsForCycle(List<TieredDriverForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredDriverForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedDriverCycle> deriveBatchedDriverCyclesFromForecast(List<TieredDriverForecast> items) {
        List<BatchedDriverCycle> out = new ArrayList<>();
        for (TieredDriverForecast item : items) {
            BatchedDriverCycle derived = BatchedDriverCycles.newBatchedDriverCycle(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyBatchedDriverCycle(BatchedDriverCycle item) {
        return FallbackDriverTargetPolicies.classifyFallbackDriverTarget(item.adjustedValue());
    }
}
