package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.fpna.driver.plan.StrictDriverPlan;
import com.acme.finance.fpna.driver.plan.TieredDriverForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAllocationDigestFromPlanBridge {
    private ScheduledAllocationDigestFromPlanBridge() {}

    public static Map<String, Double> summarizeStrictDriverPlansForDigest(List<StrictDriverPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDriverPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAllocationDigest> deriveScheduledAllocationDigestsFromPlan(List<StrictDriverPlan> items) {
        List<ScheduledAllocationDigest> out = new ArrayList<>();
        for (StrictDriverPlan item : items) {
            ScheduledAllocationDigest derived = ScheduledAllocationDigests.newScheduledAllocationDigest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignScheduledAllocationDigest(ScheduledAllocationDigest item) {
        return TieredDriverForecastPolicies.tieredDriverForecastWeight(6, true);
    }
}
