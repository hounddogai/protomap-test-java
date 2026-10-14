package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.spendctl.policybreach.review.PolicyBreachAssignment;
import com.acme.finance.spendctl.policybreach.review.PolicyBreachAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainBundleFromAssignmentBridge {
    private ApprovalChainBundleFromAssignmentBridge() {}

    public static Map<String, Double> summarizePolicyBreachAssignmentsForBundle(List<PolicyBreachAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainBundle> deriveApprovalChainBundlesFromAssignment(List<PolicyBreachAssignment> items) {
        List<ApprovalChainBundle> out = new ArrayList<>();
        for (PolicyBreachAssignment item : items) {
            ApprovalChainBundle derived = ApprovalChainBundles.newApprovalChainBundle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeApprovalChainBundle(ApprovalChainBundle item) {
        return PolicyBreachAssignmentPolicies.classifyPolicyBreachAssignment(item.weightedExposure());
    }
}
