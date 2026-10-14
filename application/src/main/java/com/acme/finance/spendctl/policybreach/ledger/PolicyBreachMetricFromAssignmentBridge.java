package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainAssignment;
import com.acme.finance.spendctl.approvalchain.assignment.ApprovalChainNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachMetricFromAssignmentBridge {
    private PolicyBreachMetricFromAssignmentBridge() {}

    public static Map<String, Double> summarizeApprovalChainAssignmentsForMetric(List<ApprovalChainAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachMetric> derivePolicyBreachMetricsFromAssignment(List<ApprovalChainAssignment> items) {
        List<PolicyBreachMetric> out = new ArrayList<>();
        for (ApprovalChainAssignment item : items) {
            PolicyBreachMetric derived = PolicyBreachMetrics.newPolicyBreachMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computePolicyBreachMetric(PolicyBreachMetric item) {
        return ApprovalChainNoticePolicies.normalizeApprovalChainNoticeCode(item.getCode());
    }
}
