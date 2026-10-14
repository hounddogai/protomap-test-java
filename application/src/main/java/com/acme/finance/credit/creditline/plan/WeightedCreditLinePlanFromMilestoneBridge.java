package com.acme.finance.credit.creditline.plan;

import com.acme.finance.credit.limitbreach.group.LimitBreachGroupPolicies;
import com.acme.finance.credit.limitbreach.group.LimitBreachMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedCreditLinePlanFromMilestoneBridge {
    private WeightedCreditLinePlanFromMilestoneBridge() {}

    public static Map<String, Double> summarizeLimitBreachMilestonesForPlan(List<LimitBreachMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedCreditLinePlan> deriveWeightedCreditLinePlansFromMilestone(List<LimitBreachMilestone> items) {
        List<WeightedCreditLinePlan> out = new ArrayList<>();
        for (LimitBreachMilestone item : items) {
            WeightedCreditLinePlan derived = WeightedCreditLinePlans.newWeightedCreditLinePlan(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateWeightedCreditLinePlan(WeightedCreditLinePlan item) {
        return LimitBreachGroupPolicies.normalizeLimitBreachGroupCode(item.getCode());
    }
}
