package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.taxops.nexus.recorditem.AdaptiveNexusSummary;
import com.acme.finance.taxops.nexus.recorditem.AdaptiveNexusSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedTaxLotAllocationFromSummaryBridge {
    private BatchedTaxLotAllocationFromSummaryBridge() {}

    public static Map<String, Double> summarizeAdaptiveNexusSummariesForAllocation(List<AdaptiveNexusSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveNexusSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedTaxLotAllocation> deriveBatchedTaxLotAllocationsFromSummary(List<AdaptiveNexusSummary> items) {
        List<BatchedTaxLotAllocation> out = new ArrayList<>();
        for (AdaptiveNexusSummary item : items) {
            BatchedTaxLotAllocation derived = BatchedTaxLotAllocations.newBatchedTaxLotAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileBatchedTaxLotAllocation(BatchedTaxLotAllocation item) {
        return AdaptiveNexusSummaryPolicies.normalizeAdaptiveNexusSummaryCode(item.getCode());
    }
}
