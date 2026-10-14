package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.credit.creditline.profile.DefaultCreditLineAssignment;
import com.acme.finance.credit.creditline.profile.FallbackCreditLineProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantMilestoneFromAssignmentBridge {
    private CovenantMilestoneFromAssignmentBridge() {}

    public static Map<String, Double> summarizeDefaultCreditLineAssignmentsForMilestone(List<DefaultCreditLineAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultCreditLineAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantMilestone> deriveCovenantMilestonesFromAssignment(List<DefaultCreditLineAssignment> items) {
        List<CovenantMilestone> out = new ArrayList<>();
        for (DefaultCreditLineAssignment item : items) {
            CovenantMilestone derived = CovenantMilestones.newCovenantMilestone(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeCovenantMilestone(CovenantMilestone item) {
        return FallbackCreditLineProfilePolicies.normalizeFallbackCreditLineProfileCode(item.getCode());
    }
}
