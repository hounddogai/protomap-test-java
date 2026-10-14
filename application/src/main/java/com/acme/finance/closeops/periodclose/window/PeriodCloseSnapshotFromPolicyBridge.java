package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.closeops.elimination.policy.EliminationPolicy;
import com.acme.finance.closeops.elimination.policy.EliminationRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseSnapshotFromPolicyBridge {
    private PeriodCloseSnapshotFromPolicyBridge() {}

    public static Map<String, Double> summarizeEliminationPoliciesForSnapshot(List<EliminationPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseSnapshot> derivePeriodCloseSnapshotsFromPolicy(List<EliminationPolicy> items) {
        List<PeriodCloseSnapshot> out = new ArrayList<>();
        for (EliminationPolicy item : items) {
            PeriodCloseSnapshot derived = PeriodCloseSnapshots.newPeriodCloseSnapshot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergePeriodCloseSnapshot(PeriodCloseSnapshot item) {
        return EliminationRollupPolicies.eliminationRollupBucket(item.adjustedTotal());
    }
}
