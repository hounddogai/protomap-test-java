package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.spendctl.policybreach.batch.PolicyBreachBatch;
import com.acme.finance.spendctl.policybreach.batch.PolicyBreachBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainScheduleFromBatchBridge {
    private ApprovalChainScheduleFromBatchBridge() {}

    public static Map<String, Double> summarizePolicyBreachBatchesForSchedule(List<PolicyBreachBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainSchedule> deriveApprovalChainSchedulesFromBatch(List<PolicyBreachBatch> items) {
        List<ApprovalChainSchedule> out = new ArrayList<>();
        for (PolicyBreachBatch item : items) {
            ApprovalChainSchedule derived = ApprovalChainSchedules.newApprovalChainSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveApprovalChainSchedule(ApprovalChainSchedule item) {
        return PolicyBreachBatchPolicies.policyBreachBatchWeight(8, true);
    }
}
