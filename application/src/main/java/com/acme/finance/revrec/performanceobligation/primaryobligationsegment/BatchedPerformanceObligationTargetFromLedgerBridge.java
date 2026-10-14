package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.revrec.performanceobligation.obligationledger.GlobalPerformanceObligationLedger;
import com.acme.finance.revrec.performanceobligation.obligationledger.PerformanceObligationReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPerformanceObligationTargetFromLedgerBridge {
    private BatchedPerformanceObligationTargetFromLedgerBridge() {}

    public static Map<String, Double> summarizeGlobalPerformanceObligationLedgersForTarget(List<GlobalPerformanceObligationLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalPerformanceObligationLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPerformanceObligationTarget> deriveBatchedPerformanceObligationTargetsFromLedger(List<GlobalPerformanceObligationLedger> items) {
        List<BatchedPerformanceObligationTarget> out = new ArrayList<>();
        for (GlobalPerformanceObligationLedger item : items) {
            BatchedPerformanceObligationTarget derived = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignBatchedPerformanceObligationTarget(BatchedPerformanceObligationTarget item) {
        return PerformanceObligationReservationPolicies.performanceObligationReservationBucket(item.effectiveValue());
    }
}
