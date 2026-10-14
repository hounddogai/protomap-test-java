package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.revrec.deferral.slot.DeferralSnapshot;
import com.acme.finance.revrec.deferral.slot.DeferralSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingCheckpointFromSnapshotBridge {
    private BillingCheckpointFromSnapshotBridge() {}

    public static Map<String, Double> summarizeDeferralSnapshotsForCheckpoint(List<DeferralSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BillingCheckpoint> deriveBillingCheckpointsFromSnapshot(List<DeferralSnapshot> items) {
        List<BillingCheckpoint> out = new ArrayList<>();
        for (DeferralSnapshot item : items) {
            BillingCheckpoint derived = BillingCheckpoints.newBillingCheckpoint(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignBillingCheckpoint(BillingCheckpoint item) {
        return DeferralSnapshotPolicies.deferralSnapshotBucket(item.projectedExposure());
    }
}
