package com.acme.finance.credit.collateral.policy;

import com.acme.finance.credit.rating.cycle.ManualRatingEntry;
import com.acme.finance.credit.rating.cycle.ScheduledRatingSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralCheckpointFromEntryBridge {
    private CollateralCheckpointFromEntryBridge() {}

    public static Map<String, Double> summarizeManualRatingEntriesForCheckpoint(List<ManualRatingEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualRatingEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralCheckpoint> deriveCollateralCheckpointsFromEntry(List<ManualRatingEntry> items) {
        List<CollateralCheckpoint> out = new ArrayList<>();
        for (ManualRatingEntry item : items) {
            CollateralCheckpoint derived = CollateralCheckpoints.newCollateralCheckpoint(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleCollateralCheckpoint(CollateralCheckpoint item) {
        return ScheduledRatingSummaryPolicies.scheduledRatingSummaryWeight(1, true);
    }
}
