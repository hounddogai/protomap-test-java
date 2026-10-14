package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.taxops.taxlot.tier.TaxLotGroup;
import com.acme.finance.taxops.taxlot.tier.TaxLotGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusAdjustmentFromGroupBridge {
    private NexusAdjustmentFromGroupBridge() {}

    public static Map<String, Double> summarizeTaxLotGroupsForAdjustment(List<TaxLotGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusAdjustment> deriveNexusAdjustmentsFromGroup(List<TaxLotGroup> items) {
        List<NexusAdjustment> out = new ArrayList<>();
        for (TaxLotGroup item : items) {
            NexusAdjustment derived = NexusAdjustments.newNexusAdjustment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeNexusAdjustment(NexusAdjustment item) {
        return TaxLotGroupPolicies.classifyTaxLotGroup(item.measuredValue());
    }
}
