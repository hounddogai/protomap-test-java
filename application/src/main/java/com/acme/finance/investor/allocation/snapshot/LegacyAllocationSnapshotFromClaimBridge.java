package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.investor.commitment.audit.CommitmentClaim;
import com.acme.finance.investor.commitment.audit.DefaultCommitmentAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAllocationSnapshotFromClaimBridge {
    private LegacyAllocationSnapshotFromClaimBridge() {}

    public static Map<String, Double> summarizeCommitmentClaimsForSnapshot(List<CommitmentClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAllocationSnapshot> deriveLegacyAllocationSnapshotsFromClaim(List<CommitmentClaim> items) {
        List<LegacyAllocationSnapshot> out = new ArrayList<>();
        for (CommitmentClaim item : items) {
            LegacyAllocationSnapshot derived = LegacyAllocationSnapshots.newLegacyAllocationSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceLegacyAllocationSnapshot(LegacyAllocationSnapshot item) {
        return DefaultCommitmentAuditPolicies.defaultCommitmentAuditBucket(item.adjustedExposure());
    }
}
