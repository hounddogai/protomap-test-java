package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.credit.covenant.covenantrecord.CovenantSummaryPolicies;
import com.acme.finance.credit.covenant.covenantrecord.LegacyCovenantTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCovenantVarianceFromTargetBridge {
    private LenientCovenantVarianceFromTargetBridge() {}

    public static Map<String, Double> summarizeLegacyCovenantTargetsForVariance(List<LegacyCovenantTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCovenantTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCovenantVariance> deriveLenientCovenantVariancesFromTarget(List<LegacyCovenantTarget> items) {
        List<LenientCovenantVariance> out = new ArrayList<>();
        for (LegacyCovenantTarget item : items) {
            LenientCovenantVariance derived = LenientCovenantVariances.newLenientCovenantVariance(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreLenientCovenantVariance(LenientCovenantVariance item) {
        return CovenantSummaryPolicies.covenantSummaryWeight(8, true);
    }
}
