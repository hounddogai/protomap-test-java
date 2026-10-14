package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.fpna.driver.snapshot.AdaptiveDriverSnapshotPolicies;
import com.acme.finance.fpna.driver.snapshot.GlobalDriverMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryHeadcountPlanCheckpointFromMilestoneBridge {
    private PrimaryHeadcountPlanCheckpointFromMilestoneBridge() {}

    public static Map<String, Double> summarizeGlobalDriverMilestonesForCheckpoint(List<GlobalDriverMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalDriverMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryHeadcountPlanCheckpoint> derivePrimaryHeadcountPlanCheckpointsFromMilestone(List<GlobalDriverMilestone> items) {
        List<PrimaryHeadcountPlanCheckpoint> out = new ArrayList<>();
        for (GlobalDriverMilestone item : items) {
            PrimaryHeadcountPlanCheckpoint derived = PrimaryHeadcountPlanCheckpoints.newPrimaryHeadcountPlanCheckpoint(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePrimaryHeadcountPlanCheckpoint(PrimaryHeadcountPlanCheckpoint item) {
        return AdaptiveDriverSnapshotPolicies.classifyAdaptiveDriverSnapshot(item.projectedVolume());
    }
}
