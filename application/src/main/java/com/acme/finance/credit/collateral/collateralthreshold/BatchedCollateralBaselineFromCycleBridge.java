package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.credit.collateral.collateralcycle.CollateralReservationPolicies;
import com.acme.finance.credit.collateral.collateralcycle.RegionalCollateralCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCollateralBaselineFromCycleBridge {
    private BatchedCollateralBaselineFromCycleBridge() {}

    public static Map<String, Double> summarizeRegionalCollateralCyclesForBaseline(List<RegionalCollateralCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalCollateralCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCollateralBaseline> deriveBatchedCollateralBaselinesFromCycle(List<RegionalCollateralCycle> items) {
        List<BatchedCollateralBaseline> out = new ArrayList<>();
        for (RegionalCollateralCycle item : items) {
            BatchedCollateralBaseline derived = BatchedCollateralBaselines.newBatchedCollateralBaseline(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeBatchedCollateralBaseline(BatchedCollateralBaseline item) {
        return CollateralReservationPolicies.collateralReservationWeight(9, true);
    }
}
