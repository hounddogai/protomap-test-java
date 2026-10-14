package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.cashmgmt.sweep.sweepcycle.StrictSweepCycle;
import com.acme.finance.cashmgmt.sweep.sweepcycle.SweepAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptivePoolSlotFromCycleBridge {
    private AdaptivePoolSlotFromCycleBridge() {}

    public static Map<String, Double> summarizeStrictSweepCyclesForSlot(List<StrictSweepCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictSweepCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptivePoolSlot> deriveAdaptivePoolSlotsFromCycle(List<StrictSweepCycle> items) {
        List<AdaptivePoolSlot> out = new ArrayList<>();
        for (StrictSweepCycle item : items) {
            AdaptivePoolSlot derived = AdaptivePoolSlots.newAdaptivePoolSlot(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitAdaptivePoolSlot(AdaptivePoolSlot item) {
        return SweepAssignmentPolicies.normalizeSweepAssignmentCode(item.getCode());
    }
}
