package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.revrec.schedule.agreement.LegacyScheduleSnapshotPolicies;
import com.acme.finance.revrec.schedule.agreement.ScheduleSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralSnapshotFromSnapshotBridge {
    private DeferralSnapshotFromSnapshotBridge() {}

    public static Map<String, Double> summarizeScheduleSnapshotsForSnapshot(List<ScheduleSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralSnapshot> deriveDeferralSnapshotsFromSnapshot(List<ScheduleSnapshot> items) {
        List<DeferralSnapshot> out = new ArrayList<>();
        for (ScheduleSnapshot item : items) {
            DeferralSnapshot derived = DeferralSnapshots.newDeferralSnapshot(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileDeferralSnapshot(DeferralSnapshot item) {
        return LegacyScheduleSnapshotPolicies.legacyScheduleSnapshotWeight(6, true);
    }
}
