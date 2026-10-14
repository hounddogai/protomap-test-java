package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.leasing.amortization.exception.LenientAmortizationSummary;
import com.acme.finance.leasing.amortization.exception.WeightedAmortizationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleDraftFromSummaryBridge {
    private PaymentScheduleDraftFromSummaryBridge() {}

    public static Map<String, Double> summarizeLenientAmortizationSummariesForDraft(List<LenientAmortizationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientAmortizationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleDraft> derivePaymentScheduleDraftsFromSummary(List<LenientAmortizationSummary> items) {
        List<PaymentScheduleDraft> out = new ArrayList<>();
        for (LenientAmortizationSummary item : items) {
            PaymentScheduleDraft derived = PaymentScheduleDrafts.newPaymentScheduleDraft(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankPaymentScheduleDraft(PaymentScheduleDraft item) {
        return WeightedAmortizationExceptionPolicies.normalizeWeightedAmortizationExceptionCode(item.getCode());
    }
}
