package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.revrec.performanceobligation.metric.BatchedPerformanceObligationCycle;
import com.acme.finance.revrec.performanceobligation.metric.PerformanceObligationMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalStandalonePriceSlotFromCycleBridge {
    private GlobalStandalonePriceSlotFromCycleBridge() {}

    public static Map<String, Double> summarizeBatchedPerformanceObligationCyclesForSlot(List<BatchedPerformanceObligationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPerformanceObligationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalStandalonePriceSlot> deriveGlobalStandalonePriceSlotsFromCycle(List<BatchedPerformanceObligationCycle> items) {
        List<GlobalStandalonePriceSlot> out = new ArrayList<>();
        for (BatchedPerformanceObligationCycle item : items) {
            GlobalStandalonePriceSlot derived = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeGlobalStandalonePriceSlot(GlobalStandalonePriceSlot item) {
        return PerformanceObligationMetricPolicies.performanceObligationMetricBucket(item.netExposure());
    }
}
