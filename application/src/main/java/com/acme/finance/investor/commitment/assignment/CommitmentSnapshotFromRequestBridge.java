package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.investor.distribution.variance.DistributionRequest;
import com.acme.finance.investor.distribution.variance.DistributionRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentSnapshotFromRequestBridge {
    private CommitmentSnapshotFromRequestBridge() {}

    public static Map<String, Double> summarizeDistributionRequestsForSnapshot(List<DistributionRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentSnapshot> deriveCommitmentSnapshotsFromRequest(List<DistributionRequest> items) {
        List<CommitmentSnapshot> out = new ArrayList<>();
        for (DistributionRequest item : items) {
            CommitmentSnapshot derived = CommitmentSnapshots.newCommitmentSnapshot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyCommitmentSnapshot(CommitmentSnapshot item) {
        return DistributionRequestPolicies.distributionRequestBucket(item.projectedValue());
    }
}
