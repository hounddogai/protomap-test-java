package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.spendctl.receipt.review.AdaptiveReceiptClaim;
import com.acme.finance.spendctl.receipt.review.ReceiptDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPolicyBreachAdjustmentFromClaimBridge {
    private ManualPolicyBreachAdjustmentFromClaimBridge() {}

    public static Map<String, Double> summarizeAdaptiveReceiptClaimsForAdjustment(List<AdaptiveReceiptClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveReceiptClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPolicyBreachAdjustment> deriveManualPolicyBreachAdjustmentsFromClaim(List<AdaptiveReceiptClaim> items) {
        List<ManualPolicyBreachAdjustment> out = new ArrayList<>();
        for (AdaptiveReceiptClaim item : items) {
            ManualPolicyBreachAdjustment derived = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveManualPolicyBreachAdjustment(ManualPolicyBreachAdjustment item) {
        return ReceiptDigestPolicies.normalizeReceiptDigestCode(item.getCode());
    }
}
