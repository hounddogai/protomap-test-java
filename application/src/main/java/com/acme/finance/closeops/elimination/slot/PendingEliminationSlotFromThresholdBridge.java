package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.closeops.periodclose.closerule.PeriodCloseThreshold;
import com.acme.finance.closeops.periodclose.closerule.PeriodCloseThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingEliminationSlotFromThresholdBridge {
    private PendingEliminationSlotFromThresholdBridge() {}

    public static Map<String, Double> summarizePeriodCloseThresholdsForSlot(List<PeriodCloseThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingEliminationSlot> derivePendingEliminationSlotsFromThreshold(List<PeriodCloseThreshold> items) {
        List<PendingEliminationSlot> out = new ArrayList<>();
        for (PeriodCloseThreshold item : items) {
            PendingEliminationSlot derived = PendingEliminationSlots.newPendingEliminationSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankPendingEliminationSlot(PendingEliminationSlot item) {
        return PeriodCloseThresholdPolicies.periodCloseThresholdWeight(4, true);
    }
}
