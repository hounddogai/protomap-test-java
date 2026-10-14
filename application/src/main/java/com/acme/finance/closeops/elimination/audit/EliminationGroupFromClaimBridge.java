package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.closeops.elimination.variance.BatchedEliminationClaim;
import com.acme.finance.closeops.elimination.variance.RegionalEliminationPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationGroupFromClaimBridge {
    private EliminationGroupFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedEliminationClaimsForGroup(List<BatchedEliminationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedEliminationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationGroup> deriveEliminationGroupsFromClaim(List<BatchedEliminationClaim> items) {
        List<EliminationGroup> out = new ArrayList<>();
        for (BatchedEliminationClaim item : items) {
            EliminationGroup derived = EliminationGroups.newEliminationGroup(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitEliminationGroup(EliminationGroup item) {
        return RegionalEliminationPolicyPolicies.regionalEliminationPolicyBucket(item.projectedExposure());
    }
}
