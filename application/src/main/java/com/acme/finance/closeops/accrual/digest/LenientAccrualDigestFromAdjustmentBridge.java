package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.closeops.reconciliation.adjustment.FallbackReconciliationAdjustment;
import com.acme.finance.closeops.reconciliation.adjustment.LenientReconciliationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientAccrualDigestFromAdjustmentBridge {
    private LenientAccrualDigestFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeFallbackReconciliationAdjustmentsForDigest(List<FallbackReconciliationAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackReconciliationAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientAccrualDigest> deriveLenientAccrualDigestsFromAdjustment(List<FallbackReconciliationAdjustment> items) {
        List<LenientAccrualDigest> out = new ArrayList<>();
        for (FallbackReconciliationAdjustment item : items) {
            LenientAccrualDigest derived = LenientAccrualDigests.newLenientAccrualDigest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeLenientAccrualDigest(LenientAccrualDigest item) {
        return LenientReconciliationPreferencePolicies.normalizeLenientReconciliationPreferenceCode(item.getCode());
    }
}
