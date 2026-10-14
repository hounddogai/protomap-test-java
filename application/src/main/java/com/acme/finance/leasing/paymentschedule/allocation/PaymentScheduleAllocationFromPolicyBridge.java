package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.leasing.lease.leasepreference.LeasePolicy;
import com.acme.finance.leasing.lease.leasepreference.LeasePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleAllocationFromPolicyBridge {
    private PaymentScheduleAllocationFromPolicyBridge() {}

    public static Map<String, Double> summarizeLeasePoliciesForAllocation(List<LeasePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeasePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleAllocation> derivePaymentScheduleAllocationsFromPolicy(List<LeasePolicy> items) {
        List<PaymentScheduleAllocation> out = new ArrayList<>();
        for (LeasePolicy item : items) {
            PaymentScheduleAllocation derived = PaymentScheduleAllocations.newPaymentScheduleAllocation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchPaymentScheduleAllocation(PaymentScheduleAllocation item) {
        return LeasePolicyPolicies.classifyLeasePolicy(item.projectedValue());
    }
}
