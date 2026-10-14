package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.taxops.nexus.checkpoint.NexusSummary;
import com.acme.finance.taxops.nexus.checkpoint.TieredNexusEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotAssignmentFromSummaryBridge {
    private TaxLotAssignmentFromSummaryBridge() {}

    public static Map<String, Double> summarizeNexusSummariesForAssignment(List<NexusSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotAssignment> deriveTaxLotAssignmentsFromSummary(List<NexusSummary> items) {
        List<TaxLotAssignment> out = new ArrayList<>();
        for (NexusSummary item : items) {
            TaxLotAssignment derived = TaxLotAssignments.newTaxLotAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankTaxLotAssignment(TaxLotAssignment item) {
        return TieredNexusEstimatePolicies.tieredNexusEstimateWeight(5, true);
    }
}
