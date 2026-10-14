package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.spendctl.spendlimit.milestone.CappedSpendLimitMilestonePolicies;
import com.acme.finance.spendctl.spendlimit.milestone.GlobalSpendLimitRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedApprovalChainSnapshotFromRecordBridge {
    private WeightedApprovalChainSnapshotFromRecordBridge() {}

    public static Map<String, Double> summarizeGlobalSpendLimitRecordsForSnapshot(List<GlobalSpendLimitRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSpendLimitRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedApprovalChainSnapshot> deriveWeightedApprovalChainSnapshotsFromRecord(List<GlobalSpendLimitRecord> items) {
        List<WeightedApprovalChainSnapshot> out = new ArrayList<>();
        for (GlobalSpendLimitRecord item : items) {
            WeightedApprovalChainSnapshot derived = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedApprovalChainSnapshotExtra(WeightedApprovalChainSnapshot item) {
        return CappedSpendLimitMilestonePolicies.cappedSpendLimitMilestoneBucket(item.weightedTotal());
    }
}
