package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.cashmgmt.liquidity.group.LiquidityGroup;
import com.acme.finance.cashmgmt.liquidity.group.LiquidityGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultSweepSlotFromGroupBridge {
    private DefaultSweepSlotFromGroupBridge() {}

    public static Map<String, Double> summarizeLiquidityGroupsForSlot(List<LiquidityGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultSweepSlot> deriveDefaultSweepSlotsFromGroup(List<LiquidityGroup> items) {
        List<DefaultSweepSlot> out = new ArrayList<>();
        for (LiquidityGroup item : items) {
            DefaultSweepSlot derived = DefaultSweepSlots.newDefaultSweepSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDefaultSweepSlot(DefaultSweepSlot item) {
        return LiquidityGroupPolicies.classifyLiquidityGroup(item.measuredValue());
    }
}
