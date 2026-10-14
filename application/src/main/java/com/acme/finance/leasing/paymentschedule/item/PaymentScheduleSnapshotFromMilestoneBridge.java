package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.leasing.paymentschedule.window.PaymentScheduleMilestone;
import com.acme.finance.leasing.paymentschedule.window.PaymentScheduleWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleSnapshotFromMilestoneBridge {
    private PaymentScheduleSnapshotFromMilestoneBridge() {}

    public static Map<String, Double> summarizePaymentScheduleMilestonesForSnapshot(List<PaymentScheduleMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleSnapshot> derivePaymentScheduleSnapshotsFromMilestone(List<PaymentScheduleMilestone> items) {
        List<PaymentScheduleSnapshot> out = new ArrayList<>();
        for (PaymentScheduleMilestone item : items) {
            PaymentScheduleSnapshot derived = PaymentScheduleSnapshots.newPaymentScheduleSnapshot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyPaymentScheduleSnapshot(PaymentScheduleSnapshot item) {
        return PaymentScheduleWindowPolicies.normalizePaymentScheduleWindowCode(item.getCode());
    }
}
