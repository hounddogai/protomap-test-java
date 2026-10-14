package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.leasing.paymentschedule.allocation.AdaptivePaymentScheduleScore;
import com.acme.finance.leasing.paymentschedule.allocation.PaymentScheduleAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementSlotFromScoreBridge {
    private RemeasurementSlotFromScoreBridge() {}

    public static Map<String, Double> summarizeAdaptivePaymentScheduleScoresForSlot(List<AdaptivePaymentScheduleScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptivePaymentScheduleScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementSlot> deriveRemeasurementSlotsFromScore(List<AdaptivePaymentScheduleScore> items) {
        List<RemeasurementSlot> out = new ArrayList<>();
        for (AdaptivePaymentScheduleScore item : items) {
            RemeasurementSlot derived = RemeasurementSlots.newRemeasurementSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeRemeasurementSlot(RemeasurementSlot item) {
        return PaymentScheduleAllocationPolicies.paymentScheduleAllocationWeight(8, true);
    }
}
