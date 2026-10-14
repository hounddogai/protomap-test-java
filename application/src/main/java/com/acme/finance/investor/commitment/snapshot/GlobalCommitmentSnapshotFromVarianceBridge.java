package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.investor.distribution.allocation.DistributionAllocationPolicies;
import com.acme.finance.investor.distribution.allocation.RollingDistributionVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCommitmentSnapshotFromVarianceBridge {
    private GlobalCommitmentSnapshotFromVarianceBridge() {}

    public static Map<String, Double> summarizeRollingDistributionVariancesForSnapshot(List<RollingDistributionVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingDistributionVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCommitmentSnapshot> deriveGlobalCommitmentSnapshotsFromVariance(List<RollingDistributionVariance> items) {
        List<GlobalCommitmentSnapshot> out = new ArrayList<>();
        for (RollingDistributionVariance item : items) {
            GlobalCommitmentSnapshot derived = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankGlobalCommitmentSnapshot(GlobalCommitmentSnapshot item) {
        return DistributionAllocationPolicies.distributionAllocationWeight(1, true);
    }
}
