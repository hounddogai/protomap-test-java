package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.leasing.paymentschedule.policy.PaymentScheduleEstimatePolicies;
import com.acme.finance.leasing.paymentschedule.policy.PaymentSchedulePolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRightOfUseSlotFromPolicyBridge {
    private LenientRightOfUseSlotFromPolicyBridge() {}

    public static Map<String, Double> summarizePaymentSchedulePoliciesForSlot(List<PaymentSchedulePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentSchedulePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRightOfUseSlot> deriveLenientRightOfUseSlotsFromPolicy(List<PaymentSchedulePolicy> items) {
        List<LenientRightOfUseSlot> out = new ArrayList<>();
        for (PaymentSchedulePolicy item : items) {
            LenientRightOfUseSlot derived = LenientRightOfUseSlots.newLenientRightOfUseSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceLenientRightOfUseSlot(LenientRightOfUseSlot item) {
        return PaymentScheduleEstimatePolicies.classifyPaymentScheduleEstimate(item.weightedValue());
    }
}
