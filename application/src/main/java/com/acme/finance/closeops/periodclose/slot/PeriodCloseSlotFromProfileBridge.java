package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.closeops.periodclose.allocation.PeriodCloseProfile;
import com.acme.finance.closeops.periodclose.allocation.WeightedPeriodCloseAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseSlotFromProfileBridge {
    private PeriodCloseSlotFromProfileBridge() {}

    public static Map<String, Double> summarizePeriodCloseProfilesForSlot(List<PeriodCloseProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseSlot> derivePeriodCloseSlotsFromProfile(List<PeriodCloseProfile> items) {
        List<PeriodCloseSlot> out = new ArrayList<>();
        for (PeriodCloseProfile item : items) {
            PeriodCloseSlot derived = PeriodCloseSlots.newPeriodCloseSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPeriodCloseSlot(PeriodCloseSlot item) {
        return WeightedPeriodCloseAllocationPolicies.classifyWeightedPeriodCloseAllocation(item.projectedLoad());
    }
}
