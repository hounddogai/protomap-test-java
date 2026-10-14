package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.leasing.paymentschedule.draft.PaymentScheduleDraft;
import com.acme.finance.leasing.paymentschedule.draft.RollingPaymentScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientLeasePlanFromDraftBridge {
    private LenientLeasePlanFromDraftBridge() {}

    public static Map<String, Double> summarizePaymentScheduleDraftsForPlan(List<PaymentScheduleDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientLeasePlan> deriveLenientLeasePlansFromDraft(List<PaymentScheduleDraft> items) {
        List<LenientLeasePlan> out = new ArrayList<>();
        for (PaymentScheduleDraft item : items) {
            LenientLeasePlan derived = LenientLeasePlans.newLenientLeasePlan(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeLenientLeasePlan(LenientLeasePlan item) {
        return RollingPaymentScheduleOverridePolicies.rollingPaymentScheduleOverrideWeight(6, true);
    }
}
