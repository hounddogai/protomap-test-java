package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.spendctl.approvalchain.chainprofile.DefaultApprovalChainProfilePolicies;
import com.acme.finance.spendctl.approvalchain.chainprofile.GlobalApprovalChainProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachBaselineFromProfileBridge {
    private PolicyBreachBaselineFromProfileBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainProfilesForBaseline(List<GlobalApprovalChainProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachBaseline> derivePolicyBreachBaselinesFromProfile(List<GlobalApprovalChainProfile> items) {
        List<PolicyBreachBaseline> out = new ArrayList<>();
        for (GlobalApprovalChainProfile item : items) {
            PolicyBreachBaseline derived = PolicyBreachBaselines.newPolicyBreachBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePolicyBreachBaseline(PolicyBreachBaseline item) {
        return DefaultApprovalChainProfilePolicies.defaultApprovalChainProfileBucket(item.netExposure());
    }
}
