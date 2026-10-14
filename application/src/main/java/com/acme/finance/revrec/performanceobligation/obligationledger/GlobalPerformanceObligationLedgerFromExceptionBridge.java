package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.revrec.performanceobligation.allocation.BatchedPerformanceObligationException;
import com.acme.finance.revrec.performanceobligation.allocation.PerformanceObligationAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPerformanceObligationLedgerFromExceptionBridge {
    private GlobalPerformanceObligationLedgerFromExceptionBridge() {}

    public static Map<String, Double> summarizeBatchedPerformanceObligationExceptionsForLedger(List<BatchedPerformanceObligationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPerformanceObligationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPerformanceObligationLedger> deriveGlobalPerformanceObligationLedgersFromException(List<BatchedPerformanceObligationException> items) {
        List<GlobalPerformanceObligationLedger> out = new ArrayList<>();
        for (BatchedPerformanceObligationException item : items) {
            GlobalPerformanceObligationLedger derived = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeGlobalPerformanceObligationLedger(GlobalPerformanceObligationLedger item) {
        return PerformanceObligationAllocationPolicies.performanceObligationAllocationWeight(4, true);
    }
}
