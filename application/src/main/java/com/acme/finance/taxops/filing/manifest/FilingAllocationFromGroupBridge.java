package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.taxops.taxlot.tier.TaxLotGroup;
import com.acme.finance.taxops.taxlot.tier.TaxLotGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingAllocationFromGroupBridge {
    private FilingAllocationFromGroupBridge() {}

    public static Map<String, Double> summarizeTaxLotGroupsForAllocation(List<TaxLotGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingAllocation> deriveFilingAllocationsFromGroup(List<TaxLotGroup> items) {
        List<FilingAllocation> out = new ArrayList<>();
        for (TaxLotGroup item : items) {
            FilingAllocation derived = FilingAllocations.newFilingAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveFilingAllocation(FilingAllocation item) {
        return TaxLotGroupPolicies.classifyTaxLotGroup(item.adjustedExposure());
    }
}
