package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.regreport.template.policy.RollingTemplatePolicy;
import com.acme.finance.regreport.template.policy.RollingTemplatePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnMilestoneFromPolicyBridge {
    private StatutoryReturnMilestoneFromPolicyBridge() {}

    public static Map<String, Double> summarizeRollingTemplatePoliciesForMilestone(List<RollingTemplatePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingTemplatePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnMilestone> deriveStatutoryReturnMilestonesFromPolicy(List<RollingTemplatePolicy> items) {
        List<StatutoryReturnMilestone> out = new ArrayList<>();
        for (RollingTemplatePolicy item : items) {
            StatutoryReturnMilestone derived = StatutoryReturnMilestones.newStatutoryReturnMilestone(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceStatutoryReturnMilestone(StatutoryReturnMilestone item) {
        return RollingTemplatePolicyPolicies.normalizeRollingTemplatePolicyCode(item.getCode());
    }
}
