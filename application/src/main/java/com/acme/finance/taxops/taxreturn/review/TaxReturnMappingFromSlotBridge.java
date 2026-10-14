package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.taxops.provision.provisionsummary.ProvisionSlot;
import com.acme.finance.taxops.provision.provisionsummary.ProvisionSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnMappingFromSlotBridge {
    private TaxReturnMappingFromSlotBridge() {}

    public static Map<String, Double> summarizeProvisionSlotsForMapping(List<ProvisionSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnMapping> deriveTaxReturnMappingsFromSlot(List<ProvisionSlot> items) {
        List<TaxReturnMapping> out = new ArrayList<>();
        for (ProvisionSlot item : items) {
            TaxReturnMapping derived = TaxReturnMappings.newTaxReturnMapping(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveTaxReturnMapping(TaxReturnMapping item) {
        return ProvisionSlotPolicies.classifyProvisionSlot(item.adjustedValue());
    }
}
