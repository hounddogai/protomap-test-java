package com.acme.finance.investor.nav.threshold;

import com.acme.finance.investor.commitment.snapshot.CommitmentBundle;
import com.acme.finance.investor.commitment.snapshot.PendingCommitmentSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavCycleFromBundleBridge {
    private NavCycleFromBundleBridge() {}

    public static Map<String, Double> summarizeCommitmentBundlesForCycle(List<CommitmentBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavCycle> deriveNavCyclesFromBundle(List<CommitmentBundle> items) {
        List<NavCycle> out = new ArrayList<>();
        for (CommitmentBundle item : items) {
            NavCycle derived = NavCycles.newNavCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveNavCycle(NavCycle item) {
        return PendingCommitmentSnapshotPolicies.classifyPendingCommitmentSnapshot(item.effectiveLoad());
    }
}
