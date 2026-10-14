package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.fpna.driver.plan.StrictDriverPlan;
import com.acme.finance.fpna.driver.plan.TieredDriverForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultHeadcountPlanAssignmentFromPlanBridge {
    private DefaultHeadcountPlanAssignmentFromPlanBridge() {}

    public static Map<String, Double> summarizeStrictDriverPlansForAssignment(List<StrictDriverPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDriverPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultHeadcountPlanAssignment> deriveDefaultHeadcountPlanAssignmentsFromPlan(List<StrictDriverPlan> items) {
        List<DefaultHeadcountPlanAssignment> out = new ArrayList<>();
        for (StrictDriverPlan item : items) {
            DefaultHeadcountPlanAssignment derived = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankDefaultHeadcountPlanAssignment(DefaultHeadcountPlanAssignment item) {
        return TieredDriverForecastPolicies.tieredDriverForecastWeight(4, true);
    }
}
