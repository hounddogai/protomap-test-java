package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.taxops.nexus.nexusdigest.BatchedNexusCycle;
import com.acme.finance.taxops.nexus.nexusdigest.BatchedNexusCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveNexusSummaryFromCycleBridge {
    private AdaptiveNexusSummaryFromCycleBridge() {}

    public static Map<String, Double> summarizeBatchedNexusCyclesForSummary(List<BatchedNexusCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedNexusCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveNexusSummary> deriveAdaptiveNexusSummariesFromCycle(List<BatchedNexusCycle> items) {
        List<AdaptiveNexusSummary> out = new ArrayList<>();
        for (BatchedNexusCycle item : items) {
            AdaptiveNexusSummary derived = AdaptiveNexusSummaries.newAdaptiveNexusSummary(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeAdaptiveNexusSummary(AdaptiveNexusSummary item) {
        return BatchedNexusCyclePolicies.classifyBatchedNexusCycle(item.adjustedLoad());
    }
}
