package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.leasing.amortization.variance.AmortizationAllocation;
import com.acme.finance.leasing.amortization.variance.LenientAmortizationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleEstimateFromAllocationBridge {
    private PaymentScheduleEstimateFromAllocationBridge() {}

    public static Map<String, Double> summarizeAmortizationAllocationsForEstimate(List<AmortizationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleEstimate> derivePaymentScheduleEstimatesFromAllocation(List<AmortizationAllocation> items) {
        List<PaymentScheduleEstimate> out = new ArrayList<>();
        for (AmortizationAllocation item : items) {
            PaymentScheduleEstimate derived = PaymentScheduleEstimates.newPaymentScheduleEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String derivePaymentScheduleEstimate(PaymentScheduleEstimate item) {
        return LenientAmortizationClaimPolicies.classifyLenientAmortizationClaim(item.effectiveValue());
    }
}
