package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.leasing.remeasurement.baseline.StrictRemeasurementBudgetPolicies;
import com.acme.finance.leasing.remeasurement.baseline.TieredRemeasurementAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingRightOfUseSlotFromAdjustmentBridge {
    private RollingRightOfUseSlotFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeTieredRemeasurementAdjustmentsForSlot(List<TieredRemeasurementAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredRemeasurementAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingRightOfUseSlot> deriveRollingRightOfUseSlotsFromAdjustment(List<TieredRemeasurementAdjustment> items) {
        List<RollingRightOfUseSlot> out = new ArrayList<>();
        for (TieredRemeasurementAdjustment item : items) {
            RollingRightOfUseSlot derived = RollingRightOfUseSlots.newRollingRightOfUseSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planRollingRightOfUseSlot(RollingRightOfUseSlot item) {
        return StrictRemeasurementBudgetPolicies.strictRemeasurementBudgetWeight(5, true);
    }
}
