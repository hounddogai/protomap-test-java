package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.leasing.paymentschedule.group.PaymentScheduleGroup;
import com.acme.finance.leasing.paymentschedule.group.PaymentScheduleLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingAmortizationAdjustmentFromGroupBridge {
    private PendingAmortizationAdjustmentFromGroupBridge() {}

    public static Map<String, Double> summarizePaymentScheduleGroupsForAdjustment(List<PaymentScheduleGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingAmortizationAdjustment> derivePendingAmortizationAdjustmentsFromGroup(List<PaymentScheduleGroup> items) {
        List<PendingAmortizationAdjustment> out = new ArrayList<>();
        for (PaymentScheduleGroup item : items) {
            PendingAmortizationAdjustment derived = PendingAmortizationAdjustments.newPendingAmortizationAdjustment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePendingAmortizationAdjustment(PendingAmortizationAdjustment item) {
        return PaymentScheduleLedgerPolicies.classifyPaymentScheduleLedger(item.effectiveValue());
    }
}
