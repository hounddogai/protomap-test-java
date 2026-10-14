package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.leasing.remeasurement.slot.RemeasurementReview;
import com.acme.finance.leasing.remeasurement.slot.RemeasurementSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentSchedulePolicyFromReviewBridge {
    private PaymentSchedulePolicyFromReviewBridge() {}

    public static Map<String, Double> summarizeRemeasurementReviewsForPolicy(List<RemeasurementReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentSchedulePolicy> derivePaymentSchedulePoliciesFromReview(List<RemeasurementReview> items) {
        List<PaymentSchedulePolicy> out = new ArrayList<>();
        for (RemeasurementReview item : items) {
            PaymentSchedulePolicy derived = PaymentSchedulePolicies.newPaymentSchedulePolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPaymentSchedulePolicy(PaymentSchedulePolicy item) {
        return RemeasurementSlotPolicies.classifyRemeasurementSlot(item.netValue());
    }
}
