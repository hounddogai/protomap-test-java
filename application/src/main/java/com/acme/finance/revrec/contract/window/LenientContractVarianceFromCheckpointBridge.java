package com.acme.finance.revrec.contract.window;

import com.acme.finance.revrec.performanceobligation.obligationsegment.StrictPerformanceObligationCheckpoint;
import com.acme.finance.revrec.performanceobligation.obligationsegment.StrictPerformanceObligationCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientContractVarianceFromCheckpointBridge {
    private LenientContractVarianceFromCheckpointBridge() {}

    public static Map<String, Double> summarizeStrictPerformanceObligationCheckpointsForVariance(List<StrictPerformanceObligationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictPerformanceObligationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientContractVariance> deriveLenientContractVariancesFromCheckpoint(List<StrictPerformanceObligationCheckpoint> items) {
        List<LenientContractVariance> out = new ArrayList<>();
        for (StrictPerformanceObligationCheckpoint item : items) {
            LenientContractVariance derived = LenientContractVariances.newLenientContractVariance(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectLenientContractVariance(LenientContractVariance item) {
        return StrictPerformanceObligationCheckpointPolicies.strictPerformanceObligationCheckpointWeight(6, true);
    }
}
