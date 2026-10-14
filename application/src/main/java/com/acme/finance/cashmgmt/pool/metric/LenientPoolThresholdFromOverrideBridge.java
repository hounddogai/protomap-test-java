package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.cashmgmt.cashposition.exception.BatchedCashPositionOverride;
import com.acme.finance.cashmgmt.cashposition.exception.CashPositionExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientPoolThresholdFromOverrideBridge {
    private LenientPoolThresholdFromOverrideBridge() {}

    public static Map<String, Double> summarizeBatchedCashPositionOverridesForThreshold(List<BatchedCashPositionOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedCashPositionOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientPoolThreshold> deriveLenientPoolThresholdsFromOverride(List<BatchedCashPositionOverride> items) {
        List<LenientPoolThreshold> out = new ArrayList<>();
        for (BatchedCashPositionOverride item : items) {
            LenientPoolThreshold derived = LenientPoolThresholds.newLenientPoolThreshold(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveLenientPoolThreshold(LenientPoolThreshold item) {
        return CashPositionExceptionPolicies.cashPositionExceptionWeight(3, true);
    }
}
