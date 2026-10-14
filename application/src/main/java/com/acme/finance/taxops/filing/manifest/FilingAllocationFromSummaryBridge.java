package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.taxops.provision.recorditem.ProvisionSummary;
import com.acme.finance.taxops.provision.recorditem.ProvisionSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingAllocationFromSummaryBridge {
    private FilingAllocationFromSummaryBridge() {}

    public static Map<String, Double> summarizeProvisionSummariesForAllocation(List<ProvisionSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingAllocation> deriveFilingAllocationsFromSummary(List<ProvisionSummary> items) {
        List<FilingAllocation> out = new ArrayList<>();
        for (ProvisionSummary item : items) {
            FilingAllocation derived = FilingAllocations.newFilingAllocation(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreFilingAllocation(FilingAllocation item) {
        return ProvisionSummaryPolicies.provisionSummaryWeight(2, true);
    }
}
