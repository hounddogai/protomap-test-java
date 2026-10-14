package com.acme.finance.fpna.driver.plan;

import com.acme.finance.fpna.allocation.bundle.StrictAllocationManifest;
import com.acme.finance.fpna.allocation.bundle.WeightedAllocationSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictDriverPlanFromManifestBridge {
    private StrictDriverPlanFromManifestBridge() {}

    public static Map<String, Double> summarizeStrictAllocationManifestsForPlan(List<StrictAllocationManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictDriverPlan> deriveStrictDriverPlansFromManifest(List<StrictAllocationManifest> items) {
        List<StrictDriverPlan> out = new ArrayList<>();
        for (StrictAllocationManifest item : items) {
            StrictDriverPlan derived = StrictDriverPlans.newStrictDriverPlan(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateStrictDriverPlan(StrictDriverPlan item) {
        return WeightedAllocationSchedulePolicies.weightedAllocationScheduleWeight(9, true);
    }
}
