package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.credit.rating.snapshot.CappedRatingMilestone;
import com.acme.finance.credit.rating.snapshot.CappedRatingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantCheckpointFromMilestoneBridge {
    private CovenantCheckpointFromMilestoneBridge() {}

    public static Map<String, Double> summarizeCappedRatingMilestonesForCheckpoint(List<CappedRatingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRatingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantCheckpoint> deriveCovenantCheckpointsFromMilestone(List<CappedRatingMilestone> items) {
        List<CovenantCheckpoint> out = new ArrayList<>();
        for (CappedRatingMilestone item : items) {
            CovenantCheckpoint derived = CovenantCheckpoints.newCovenantCheckpoint(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCovenantCheckpoint(CovenantCheckpoint item) {
        return CappedRatingMilestonePolicies.normalizeCappedRatingMilestoneCode(item.getCode());
    }
}
