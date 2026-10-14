package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.credit.covenant.milestone.FallbackCovenantAssignment;
import com.acme.finance.credit.covenant.milestone.FallbackCovenantAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCreditLineMilestoneFromAssignmentBridge {
    private FallbackCreditLineMilestoneFromAssignmentBridge() {}

    public static Map<String, Double> summarizeFallbackCovenantAssignmentsForMilestone(List<FallbackCovenantAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCovenantAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCreditLineMilestone> deriveFallbackCreditLineMilestonesFromAssignment(List<FallbackCovenantAssignment> items) {
        List<FallbackCreditLineMilestone> out = new ArrayList<>();
        for (FallbackCovenantAssignment item : items) {
            FallbackCreditLineMilestone derived = FallbackCreditLineMilestones.newFallbackCreditLineMilestone(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceFallbackCreditLineMilestone(FallbackCreditLineMilestone item) {
        return FallbackCovenantAssignmentPolicies.fallbackCovenantAssignmentWeight(6, true);
    }
}
