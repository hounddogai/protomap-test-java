package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.revrec.schedule.slot.ScheduleRule;
import com.acme.finance.revrec.schedule.slot.StrictScheduleSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveScheduleVarianceFromRuleBridge {
    private AdaptiveScheduleVarianceFromRuleBridge() {}

    public static Map<String, Double> summarizeScheduleRulesForVariance(List<ScheduleRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveScheduleVariance> deriveAdaptiveScheduleVariancesFromRule(List<ScheduleRule> items) {
        List<AdaptiveScheduleVariance> out = new ArrayList<>();
        for (ScheduleRule item : items) {
            AdaptiveScheduleVariance derived = AdaptiveScheduleVariances.newAdaptiveScheduleVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyAdaptiveScheduleVariance(AdaptiveScheduleVariance item) {
        return StrictScheduleSlotPolicies.strictScheduleSlotWeight(8, true);
    }
}
