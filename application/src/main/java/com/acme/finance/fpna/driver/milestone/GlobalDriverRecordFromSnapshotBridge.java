package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.fpna.allocation.window.BatchedAllocationSnapshot;
import com.acme.finance.fpna.allocation.window.CappedAllocationDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalDriverRecordFromSnapshotBridge {
    private GlobalDriverRecordFromSnapshotBridge() {}

    public static Map<String, Double> summarizeBatchedAllocationSnapshotsForRecord(List<BatchedAllocationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedAllocationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalDriverRecord> deriveGlobalDriverRecordsFromSnapshot(List<BatchedAllocationSnapshot> items) {
        List<GlobalDriverRecord> out = new ArrayList<>();
        for (BatchedAllocationSnapshot item : items) {
            GlobalDriverRecord derived = GlobalDriverRecords.newGlobalDriverRecord(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveGlobalDriverRecord(GlobalDriverRecord item) {
        return CappedAllocationDraftPolicies.normalizeCappedAllocationDraftCode(item.getCode());
    }
}
