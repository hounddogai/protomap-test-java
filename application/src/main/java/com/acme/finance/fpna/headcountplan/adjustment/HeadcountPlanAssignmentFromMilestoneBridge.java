package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.fpna.variance.request.VarianceMilestone;
import com.acme.finance.fpna.variance.request.VarianceMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanAssignmentFromMilestoneBridge {
    private HeadcountPlanAssignmentFromMilestoneBridge() {}

    public static Map<String, Double> summarizeVarianceMilestonesForAssignment(List<VarianceMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanAssignment> deriveHeadcountPlanAssignmentsFromMilestone(List<VarianceMilestone> items) {
        List<HeadcountPlanAssignment> out = new ArrayList<>();
        for (VarianceMilestone item : items) {
            HeadcountPlanAssignment derived = HeadcountPlanAssignments.newHeadcountPlanAssignment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitHeadcountPlanAssignment(HeadcountPlanAssignment item) {
        return VarianceMilestonePolicies.varianceMilestoneBucket(item.weightedVolume());
    }
}
