package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.leasing.renewal.group.RegionalRenewalNotice;
import com.acme.finance.leasing.renewal.group.TieredRenewalGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPaymentScheduleReservationFromNoticeBridge {
    private BatchedPaymentScheduleReservationFromNoticeBridge() {}

    public static Map<String, Double> summarizeRegionalRenewalNoticesForReservation(List<RegionalRenewalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalRenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPaymentScheduleReservation> deriveBatchedPaymentScheduleReservationsFromNotice(List<RegionalRenewalNotice> items) {
        List<BatchedPaymentScheduleReservation> out = new ArrayList<>();
        for (RegionalRenewalNotice item : items) {
            BatchedPaymentScheduleReservation derived = BatchedPaymentScheduleReservations.newBatchedPaymentScheduleReservation(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitBatchedPaymentScheduleReservation(BatchedPaymentScheduleReservation item) {
        return TieredRenewalGroupPolicies.tieredRenewalGroupWeight(4, true);
    }
}
