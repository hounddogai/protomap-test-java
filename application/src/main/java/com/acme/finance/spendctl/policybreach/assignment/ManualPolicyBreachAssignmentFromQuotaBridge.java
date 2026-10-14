package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.spendctl.approvalchain.quota.ApprovalChainQuota;
import com.acme.finance.spendctl.approvalchain.quota.ApprovalChainQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPolicyBreachAssignmentFromQuotaBridge {
    private ManualPolicyBreachAssignmentFromQuotaBridge() {}

    public static Map<String, Double> summarizeApprovalChainQuotasForAssignment(List<ApprovalChainQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPolicyBreachAssignment> deriveManualPolicyBreachAssignmentsFromQuota(List<ApprovalChainQuota> items) {
        List<ManualPolicyBreachAssignment> out = new ArrayList<>();
        for (ApprovalChainQuota item : items) {
            ManualPolicyBreachAssignment derived = ManualPolicyBreachAssignments.newManualPolicyBreachAssignment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualPolicyBreachAssignment(ManualPolicyBreachAssignment item) {
        return ApprovalChainQuotaPolicies.classifyApprovalChainQuota(item.projectedLoad());
    }
}
