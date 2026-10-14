package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.leasing.renewal.forecast.RenewalNotice;
import com.acme.finance.leasing.renewal.forecast.RenewalPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleAllocationFromNoticeBridge {
    private PaymentScheduleAllocationFromNoticeBridge() {}

    public static Map<String, Double> summarizeRenewalNoticesForAllocation(List<RenewalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleAllocation> derivePaymentScheduleAllocationsFromNotice(List<RenewalNotice> items) {
        List<PaymentScheduleAllocation> out = new ArrayList<>();
        for (RenewalNotice item : items) {
            PaymentScheduleAllocation derived = PaymentScheduleAllocations.newPaymentScheduleAllocation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignPaymentScheduleAllocation(PaymentScheduleAllocation item) {
        return RenewalPolicyPolicies.renewalPolicyWeight(8, true);
    }
}
