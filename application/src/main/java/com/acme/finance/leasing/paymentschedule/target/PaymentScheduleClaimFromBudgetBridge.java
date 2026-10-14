package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.leasing.rightofuse.usetier.PrimaryRightOfUseTierPolicies;
import com.acme.finance.leasing.rightofuse.usetier.RightOfUseBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleClaimFromBudgetBridge {
    private PaymentScheduleClaimFromBudgetBridge() {}

    public static Map<String, Double> summarizeRightOfUseBudgetsForClaim(List<RightOfUseBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleClaim> derivePaymentScheduleClaimsFromBudget(List<RightOfUseBudget> items) {
        List<PaymentScheduleClaim> out = new ArrayList<>();
        for (RightOfUseBudget item : items) {
            PaymentScheduleClaim derived = PaymentScheduleClaims.newPaymentScheduleClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergePaymentScheduleClaim(PaymentScheduleClaim item) {
        return PrimaryRightOfUseTierPolicies.primaryRightOfUseTierBucket(item.netLoad());
    }
}
