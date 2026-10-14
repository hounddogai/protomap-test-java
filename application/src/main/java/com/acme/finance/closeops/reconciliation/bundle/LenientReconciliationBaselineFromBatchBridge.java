package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatch;
import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientReconciliationBaselineFromBatchBridge {
    private LenientReconciliationBaselineFromBatchBridge() {}

    public static Map<String, Double> summarizeLegacyPeriodCloseBatchesForBaseline(List<LegacyPeriodCloseBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPeriodCloseBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientReconciliationBaseline> deriveLenientReconciliationBaselinesFromBatch(List<LegacyPeriodCloseBatch> items) {
        List<LenientReconciliationBaseline> out = new ArrayList<>();
        for (LegacyPeriodCloseBatch item : items) {
            LenientReconciliationBaseline derived = LenientReconciliationBaselines.newLenientReconciliationBaseline(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateLenientReconciliationBaseline(LenientReconciliationBaseline item) {
        return LegacyPeriodCloseBatchPolicies.normalizeLegacyPeriodCloseBatchCode(item.getCode());
    }
}
