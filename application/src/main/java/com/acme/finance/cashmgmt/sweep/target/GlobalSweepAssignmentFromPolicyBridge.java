package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.cashmgmt.sweep.policy.PrimarySweepPolicy;
import com.acme.finance.cashmgmt.sweep.policy.SweepTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalSweepAssignmentFromPolicyBridge {
    private GlobalSweepAssignmentFromPolicyBridge() {}

    public static Map<String, Double> summarizePrimarySweepPoliciesForAssignment(List<PrimarySweepPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimarySweepPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalSweepAssignment> deriveGlobalSweepAssignmentsFromPolicy(List<PrimarySweepPolicy> items) {
        List<GlobalSweepAssignment> out = new ArrayList<>();
        for (PrimarySweepPolicy item : items) {
            GlobalSweepAssignment derived = GlobalSweepAssignments.newGlobalSweepAssignment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleGlobalSweepAssignment(GlobalSweepAssignment item) {
        return SweepTierPolicies.classifySweepTier(item.projectedVolume());
    }
}
