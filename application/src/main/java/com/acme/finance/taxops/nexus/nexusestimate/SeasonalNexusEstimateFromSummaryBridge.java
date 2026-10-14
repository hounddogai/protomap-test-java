package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.taxops.nexus.checkpoint.NexusSummary;
import com.acme.finance.taxops.nexus.checkpoint.NexusSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalNexusEstimateFromSummaryBridge {
    private SeasonalNexusEstimateFromSummaryBridge() {}

    public static Map<String, Double> summarizeNexusSummariesForEstimate(List<NexusSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalNexusEstimate> deriveSeasonalNexusEstimatesFromSummary(List<NexusSummary> items) {
        List<SeasonalNexusEstimate> out = new ArrayList<>();
        for (NexusSummary item : items) {
            SeasonalNexusEstimate derived = SeasonalNexusEstimates.newSeasonalNexusEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applySeasonalNexusEstimate(SeasonalNexusEstimate item) {
        return NexusSummaryPolicies.normalizeNexusSummaryCode(item.getCode());
    }
}
