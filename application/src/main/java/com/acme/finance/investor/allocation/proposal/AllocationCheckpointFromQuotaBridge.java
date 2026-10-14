package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.investor.commitment.mapping.CommitmentEntryPolicies;
import com.acme.finance.investor.commitment.mapping.CommitmentQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationCheckpointFromQuotaBridge {
    private AllocationCheckpointFromQuotaBridge() {}

    public static Map<String, Double> summarizeCommitmentQuotasForCheckpoint(List<CommitmentQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationCheckpoint> deriveAllocationCheckpointsFromQuota(List<CommitmentQuota> items) {
        List<AllocationCheckpoint> out = new ArrayList<>();
        for (CommitmentQuota item : items) {
            AllocationCheckpoint derived = AllocationCheckpoints.newAllocationCheckpoint(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyAllocationCheckpoint(AllocationCheckpoint item) {
        return CommitmentEntryPolicies.commitmentEntryBucket(item.effectiveValue());
    }
}
