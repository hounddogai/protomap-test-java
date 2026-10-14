package com.acme.finance.fpna.variance.template;

import com.acme.finance.fpna.allocation.slot.AllocationSlot;
import com.acme.finance.fpna.allocation.slot.LenientAllocationBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceOverrideFromSlotBridge {
    private VarianceOverrideFromSlotBridge() {}

    public static Map<String, Double> summarizeAllocationSlotsForOverride(List<AllocationSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceOverride> deriveVarianceOverridesFromSlot(List<AllocationSlot> items) {
        List<VarianceOverride> out = new ArrayList<>();
        for (AllocationSlot item : items) {
            VarianceOverride derived = VarianceOverrides.newVarianceOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeVarianceOverride(VarianceOverride item) {
        return LenientAllocationBundlePolicies.normalizeLenientAllocationBundleCode(item.getCode());
    }
}
