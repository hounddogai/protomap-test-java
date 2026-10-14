package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.regreport.attestation.group.AdaptiveAttestationGroup;
import com.acme.finance.regreport.attestation.group.ScheduledAttestationBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedValidationPlanFromGroupBridge {
    private WeightedValidationPlanFromGroupBridge() {}

    public static Map<String, Double> summarizeAdaptiveAttestationGroupsForPlan(List<AdaptiveAttestationGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveAttestationGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedValidationPlan> deriveWeightedValidationPlansFromGroup(List<AdaptiveAttestationGroup> items) {
        List<WeightedValidationPlan> out = new ArrayList<>();
        for (AdaptiveAttestationGroup item : items) {
            WeightedValidationPlan derived = WeightedValidationPlans.newWeightedValidationPlan(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreWeightedValidationPlan(WeightedValidationPlan item) {
        return ScheduledAttestationBaselinePolicies.scheduledAttestationBaselineBucket(item.effectiveExposure());
    }
}
