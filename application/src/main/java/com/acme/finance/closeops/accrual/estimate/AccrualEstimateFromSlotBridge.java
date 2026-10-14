package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.closeops.periodclose.slot.PeriodCloseSlot;
import com.acme.finance.closeops.periodclose.slot.PeriodCloseSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualEstimateFromSlotBridge {
    private AccrualEstimateFromSlotBridge() {}

    public static Map<String, Double> summarizePeriodCloseSlotsForEstimate(List<PeriodCloseSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualEstimate> deriveAccrualEstimatesFromSlot(List<PeriodCloseSlot> items) {
        List<AccrualEstimate> out = new ArrayList<>();
        for (PeriodCloseSlot item : items) {
            AccrualEstimate derived = AccrualEstimates.newAccrualEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleAccrualEstimate(AccrualEstimate item) {
        return PeriodCloseSlotPolicies.normalizePeriodCloseSlotCode(item.getCode());
    }
}
