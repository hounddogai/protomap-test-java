package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.spendctl.approvalchain.overrideitem.ApprovalChainSnapshot;
import com.acme.finance.spendctl.approvalchain.overrideitem.WeightedApprovalChainClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitSlotFromSnapshotBridge {
    private SpendLimitSlotFromSnapshotBridge() {}

    public static Map<String, Double> summarizeApprovalChainSnapshotsForSlot(List<ApprovalChainSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitSlot> deriveSpendLimitSlotsFromSnapshot(List<ApprovalChainSnapshot> items) {
        List<SpendLimitSlot> out = new ArrayList<>();
        for (ApprovalChainSnapshot item : items) {
            SpendLimitSlot derived = SpendLimitSlots.newSpendLimitSlot(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeSpendLimitSlot(SpendLimitSlot item) {
        return WeightedApprovalChainClaimPolicies.weightedApprovalChainClaimBucket(item.projectedExposure());
    }
}
