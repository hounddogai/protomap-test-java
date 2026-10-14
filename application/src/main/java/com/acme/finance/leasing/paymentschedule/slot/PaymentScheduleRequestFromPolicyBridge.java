package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicy;
import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleRequestFromPolicyBridge {
    private PaymentScheduleRequestFromPolicyBridge() {}

    public static Map<String, Double> summarizeRemeasurementPoliciesForRequest(List<RemeasurementPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleRequest> derivePaymentScheduleRequestsFromPolicy(List<RemeasurementPolicy> items) {
        List<PaymentScheduleRequest> out = new ArrayList<>();
        for (RemeasurementPolicy item : items) {
            PaymentScheduleRequest derived = PaymentScheduleRequests.newPaymentScheduleRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignPaymentScheduleRequest(PaymentScheduleRequest item) {
        return RemeasurementPolicyPolicies.remeasurementPolicyWeight(2, true);
    }
}
