package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.leasing.paymentschedule.draft.PaymentScheduleDraft;
import com.acme.finance.leasing.paymentschedule.draft.RollingPaymentScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAmortizationPolicyFromDraftBridge {
    private LegacyAmortizationPolicyFromDraftBridge() {}

    public static Map<String, Double> summarizePaymentScheduleDraftsForPolicy(List<PaymentScheduleDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAmortizationPolicy> deriveLegacyAmortizationPoliciesFromDraft(List<PaymentScheduleDraft> items) {
        List<LegacyAmortizationPolicy> out = new ArrayList<>();
        for (PaymentScheduleDraft item : items) {
            LegacyAmortizationPolicy derived = LegacyAmortizationPolicies.newLegacyAmortizationPolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceLegacyAmortizationPolicy(LegacyAmortizationPolicy item) {
        return RollingPaymentScheduleOverridePolicies.rollingPaymentScheduleOverrideWeight(2, true);
    }
}
