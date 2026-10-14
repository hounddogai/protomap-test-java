package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.leasing.paymentschedule.group.LegacyPaymentScheduleReservation;
import com.acme.finance.leasing.paymentschedule.group.PaymentScheduleLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualLeaseQuotaFromReservationBridge {
    private ManualLeaseQuotaFromReservationBridge() {}

    public static Map<String, Double> summarizeLegacyPaymentScheduleReservationsForQuota(List<LegacyPaymentScheduleReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPaymentScheduleReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualLeaseQuota> deriveManualLeaseQuotasFromReservation(List<LegacyPaymentScheduleReservation> items) {
        List<ManualLeaseQuota> out = new ArrayList<>();
        for (LegacyPaymentScheduleReservation item : items) {
            ManualLeaseQuota derived = ManualLeaseQuotas.newManualLeaseQuota(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveManualLeaseQuota(ManualLeaseQuota item) {
        return PaymentScheduleLedgerPolicies.classifyPaymentScheduleLedger(item.weightedVolume());
    }
}
