package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.cashmgmt.pool.ledger.FallbackPoolLedger;
import com.acme.finance.cashmgmt.pool.ledger.FallbackPoolLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientPoolThresholdFromLedgerBridge {
    private LenientPoolThresholdFromLedgerBridge() {}

    public static Map<String, Double> summarizeFallbackPoolLedgersForThreshold(List<FallbackPoolLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPoolLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LenientPoolThreshold> deriveLenientPoolThresholdsFromLedger(List<FallbackPoolLedger> items) {
        List<LenientPoolThreshold> out = new ArrayList<>();
        for (FallbackPoolLedger item : items) {
            LenientPoolThreshold derived = LenientPoolThresholds.newLenientPoolThreshold(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceLenientPoolThreshold(LenientPoolThreshold item) {
        return FallbackPoolLedgerPolicies.fallbackPoolLedgerWeight(3, true);
    }
}
