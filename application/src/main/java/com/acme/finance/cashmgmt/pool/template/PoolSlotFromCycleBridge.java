package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.cashmgmt.sweep.profile.SweepCycle;
import com.acme.finance.cashmgmt.sweep.profile.SweepCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolSlotFromCycleBridge {
    private PoolSlotFromCycleBridge() {}

    public static Map<String, Double> summarizeSweepCyclesForSlot(List<SweepCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolSlot> derivePoolSlotsFromCycle(List<SweepCycle> items) {
        List<PoolSlot> out = new ArrayList<>();
        for (SweepCycle item : items) {
            PoolSlot derived = PoolSlots.newPoolSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balancePoolSlot(PoolSlot item) {
        return SweepCyclePolicies.sweepCycleWeight(7, true);
    }
}
