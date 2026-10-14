package com.acme.finance.investor.commitment.digest;

import com.acme.finance.investor.allocation.rule.AllocationSchedulePolicies;
import com.acme.finance.investor.allocation.rule.DefaultAllocationPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualCommitmentGroupFromPolicyBridge {
    private ManualCommitmentGroupFromPolicyBridge() {}

    public static Map<String, Double> summarizeDefaultAllocationPoliciesForGroup(List<DefaultAllocationPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultAllocationPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualCommitmentGroup> deriveManualCommitmentGroupsFromPolicy(List<DefaultAllocationPolicy> items) {
        List<ManualCommitmentGroup> out = new ArrayList<>();
        for (DefaultAllocationPolicy item : items) {
            ManualCommitmentGroup derived = ManualCommitmentGroups.newManualCommitmentGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualCommitmentGroup(ManualCommitmentGroup item) {
        return AllocationSchedulePolicies.normalizeAllocationScheduleCode(item.getCode());
    }
}
