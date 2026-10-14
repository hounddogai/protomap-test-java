package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.taxops.taxlot.request.TaxLotAssignment;
import com.acme.finance.taxops.taxlot.request.TaxLotRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalNexusEstimateFromAssignmentBridge {
    private SeasonalNexusEstimateFromAssignmentBridge() {}

    public static Map<String, Double> summarizeTaxLotAssignmentsForEstimate(List<TaxLotAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalNexusEstimate> deriveSeasonalNexusEstimatesFromAssignment(List<TaxLotAssignment> items) {
        List<SeasonalNexusEstimate> out = new ArrayList<>();
        for (TaxLotAssignment item : items) {
            SeasonalNexusEstimate derived = SeasonalNexusEstimates.newSeasonalNexusEstimate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitSeasonalNexusEstimate(SeasonalNexusEstimate item) {
        return TaxLotRequestPolicies.classifyTaxLotRequest(item.weightedVolume());
    }
}
