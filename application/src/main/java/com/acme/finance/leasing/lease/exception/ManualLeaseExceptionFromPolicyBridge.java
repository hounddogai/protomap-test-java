package com.acme.finance.leasing.lease.exception;

import com.acme.finance.leasing.paymentschedule.policy.PaymentScheduleEstimatePolicies;
import com.acme.finance.leasing.paymentschedule.policy.PaymentSchedulePolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualLeaseExceptionFromPolicyBridge {
    private ManualLeaseExceptionFromPolicyBridge() {}

    public static Map<String, Double> summarizePaymentSchedulePoliciesForException(List<PaymentSchedulePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentSchedulePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualLeaseException> deriveManualLeaseExceptionsFromPolicy(List<PaymentSchedulePolicy> items) {
        List<ManualLeaseException> out = new ArrayList<>();
        for (PaymentSchedulePolicy item : items) {
            ManualLeaseException derived = ManualLeaseExceptions.newManualLeaseException(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualLeaseException(ManualLeaseException item) {
        return PaymentScheduleEstimatePolicies.classifyPaymentScheduleEstimate(item.projectedTotal());
    }
}
