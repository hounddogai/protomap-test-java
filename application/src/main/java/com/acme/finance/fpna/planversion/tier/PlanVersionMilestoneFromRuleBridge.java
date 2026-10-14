package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.fpna.driver.tier.PendingDriverRule;
import com.acme.finance.fpna.driver.tier.PrimaryDriverOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionMilestoneFromRuleBridge {
    private PlanVersionMilestoneFromRuleBridge() {}

    public static Map<String, Double> summarizePendingDriverRulesForMilestone(List<PendingDriverRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingDriverRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionMilestone> derivePlanVersionMilestonesFromRule(List<PendingDriverRule> items) {
        List<PlanVersionMilestone> out = new ArrayList<>();
        for (PendingDriverRule item : items) {
            PlanVersionMilestone derived = PlanVersionMilestones.newPlanVersionMilestone(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computePlanVersionMilestone(PlanVersionMilestone item) {
        return PrimaryDriverOverridePolicies.primaryDriverOverrideBucket(item.adjustedExposure());
    }
}
