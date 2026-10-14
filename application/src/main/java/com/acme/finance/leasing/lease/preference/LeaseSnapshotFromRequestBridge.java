package com.acme.finance.leasing.lease.preference;

import com.acme.finance.leasing.paymentschedule.slot.PaymentScheduleRequest;
import com.acme.finance.leasing.paymentschedule.slot.PaymentScheduleRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseSnapshotFromRequestBridge {
    private LeaseSnapshotFromRequestBridge() {}

    public static Map<String, Double> summarizePaymentScheduleRequestsForSnapshot(List<PaymentScheduleRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseSnapshot> deriveLeaseSnapshotsFromRequest(List<PaymentScheduleRequest> items) {
        List<LeaseSnapshot> out = new ArrayList<>();
        for (PaymentScheduleRequest item : items) {
            LeaseSnapshot derived = LeaseSnapshots.newLeaseSnapshot(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleLeaseSnapshot(LeaseSnapshot item) {
        return PaymentScheduleRequestPolicies.normalizePaymentScheduleRequestCode(item.getCode());
    }
}
