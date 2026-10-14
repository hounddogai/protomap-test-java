package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.credit.collateral.collateralcycle.ManualCollateralAssignment;
import com.acme.finance.credit.collateral.collateralcycle.RegionalCollateralCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachBatchFromAssignmentBridge {
    private LimitBreachBatchFromAssignmentBridge() {}

    public static Map<String, Double> summarizeManualCollateralAssignmentsForBatch(List<ManualCollateralAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualCollateralAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachBatch> deriveLimitBreachBatchesFromAssignment(List<ManualCollateralAssignment> items) {
        List<LimitBreachBatch> out = new ArrayList<>();
        for (ManualCollateralAssignment item : items) {
            LimitBreachBatch derived = LimitBreachBatches.newLimitBreachBatch(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateLimitBreachBatch(LimitBreachBatch item) {
        return RegionalCollateralCyclePolicies.regionalCollateralCycleWeight(2, true);
    }
}
