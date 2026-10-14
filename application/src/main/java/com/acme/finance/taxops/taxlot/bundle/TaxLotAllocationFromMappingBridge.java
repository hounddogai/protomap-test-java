package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.taxops.nexus.schedule.FallbackNexusSegmentPolicies;
import com.acme.finance.taxops.nexus.schedule.PendingNexusMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotAllocationFromMappingBridge {
    private TaxLotAllocationFromMappingBridge() {}

    public static Map<String, Double> summarizePendingNexusMappingsForAllocation(List<PendingNexusMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingNexusMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotAllocation> deriveTaxLotAllocationsFromMapping(List<PendingNexusMapping> items) {
        List<TaxLotAllocation> out = new ArrayList<>();
        for (PendingNexusMapping item : items) {
            TaxLotAllocation derived = TaxLotAllocations.newTaxLotAllocation(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planTaxLotAllocation(TaxLotAllocation item) {
        return FallbackNexusSegmentPolicies.fallbackNexusSegmentBucket(item.measuredValue());
    }
}
