package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.leasing.rightofuse.budget.FallbackRightOfUseSegment;
import com.acme.finance.leasing.rightofuse.budget.TieredRightOfUseBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementSlotFromSegmentBridge {
    private RemeasurementSlotFromSegmentBridge() {}

    public static Map<String, Double> summarizeFallbackRightOfUseSegmentsForSlot(List<FallbackRightOfUseSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackRightOfUseSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementSlot> deriveRemeasurementSlotsFromSegment(List<FallbackRightOfUseSegment> items) {
        List<RemeasurementSlot> out = new ArrayList<>();
        for (FallbackRightOfUseSegment item : items) {
            RemeasurementSlot derived = RemeasurementSlots.newRemeasurementSlot(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRemeasurementSlot(RemeasurementSlot item) {
        return TieredRightOfUseBudgetPolicies.normalizeTieredRightOfUseBudgetCode(item.getCode());
    }
}
