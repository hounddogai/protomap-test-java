package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.taxops.nexus.recorditem.AdaptiveNexusSummaryPolicies;
import com.acme.finance.taxops.nexus.recorditem.NexusSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFilingEstimateFromSlotBridge {
    private SeasonalFilingEstimateFromSlotBridge() {}

    public static Map<String, Double> summarizeNexusSlotsForEstimate(List<NexusSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFilingEstimate> deriveSeasonalFilingEstimatesFromSlot(List<NexusSlot> items) {
        List<SeasonalFilingEstimate> out = new ArrayList<>();
        for (NexusSlot item : items) {
            SeasonalFilingEstimate derived = SeasonalFilingEstimates.newSeasonalFilingEstimate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceSeasonalFilingEstimate(SeasonalFilingEstimate item) {
        return AdaptiveNexusSummaryPolicies.normalizeAdaptiveNexusSummaryCode(item.getCode());
    }
}
