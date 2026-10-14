package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.leasing.paymentschedule.item.PaymentScheduleItemPolicies;
import com.acme.finance.leasing.paymentschedule.item.PaymentScheduleSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRemeasurementRollupFromSnapshotBridge {
    private PendingRemeasurementRollupFromSnapshotBridge() {}

    public static Map<String, Double> summarizePaymentScheduleSnapshotsForRollup(List<PaymentScheduleSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRemeasurementRollup> derivePendingRemeasurementRollupsFromSnapshot(List<PaymentScheduleSnapshot> items) {
        List<PendingRemeasurementRollup> out = new ArrayList<>();
        for (PaymentScheduleSnapshot item : items) {
            PendingRemeasurementRollup derived = PendingRemeasurementRollups.newPendingRemeasurementRollup(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimatePendingRemeasurementRollup(PendingRemeasurementRollup item) {
        return PaymentScheduleItemPolicies.normalizePaymentScheduleItemCode(item.getCode());
    }
}
