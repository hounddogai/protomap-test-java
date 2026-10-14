package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.fpna.allocation.estimate.AllocationSchedulePolicies;
import com.acme.finance.fpna.allocation.estimate.AllocationSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedScenarioMilestoneFromSnapshotBridge {
    private CappedScenarioMilestoneFromSnapshotBridge() {}

    public static Map<String, Double> summarizeAllocationSnapshotsForMilestone(List<AllocationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedScenarioMilestone> deriveCappedScenarioMilestonesFromSnapshot(List<AllocationSnapshot> items) {
        List<CappedScenarioMilestone> out = new ArrayList<>();
        for (AllocationSnapshot item : items) {
            CappedScenarioMilestone derived = CappedScenarioMilestones.newCappedScenarioMilestone(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleCappedScenarioMilestone(CappedScenarioMilestone item) {
        return AllocationSchedulePolicies.allocationScheduleBucket(item.netTotal());
    }
}
