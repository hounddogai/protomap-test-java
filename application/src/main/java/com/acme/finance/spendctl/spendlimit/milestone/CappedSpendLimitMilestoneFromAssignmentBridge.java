package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.spendctl.approvalchain.threshold.GlobalApprovalChainPreferencePolicies;
import com.acme.finance.spendctl.approvalchain.threshold.PrimaryApprovalChainAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedSpendLimitMilestoneFromAssignmentBridge {
    private CappedSpendLimitMilestoneFromAssignmentBridge() {}

    public static Map<String, Double> summarizePrimaryApprovalChainAssignmentsForMilestone(List<PrimaryApprovalChainAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryApprovalChainAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedSpendLimitMilestone> deriveCappedSpendLimitMilestonesFromAssignment(List<PrimaryApprovalChainAssignment> items) {
        List<CappedSpendLimitMilestone> out = new ArrayList<>();
        for (PrimaryApprovalChainAssignment item : items) {
            CappedSpendLimitMilestone derived = CappedSpendLimitMilestones.newCappedSpendLimitMilestone(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleCappedSpendLimitMilestone(CappedSpendLimitMilestone item) {
        return GlobalApprovalChainPreferencePolicies.globalApprovalChainPreferenceWeight(1, true);
    }
}
