package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.leasing.lease.entry.WeightedLeaseCheckpoint;
import com.acme.finance.leasing.lease.entry.WeightedLeaseCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyRightOfUseDraftFromCheckpointBridge {
    private LegacyRightOfUseDraftFromCheckpointBridge() {}

    public static Map<String, Double> summarizeWeightedLeaseCheckpointsForDraft(List<WeightedLeaseCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedLeaseCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyRightOfUseDraft> deriveLegacyRightOfUseDraftsFromCheckpoint(List<WeightedLeaseCheckpoint> items) {
        List<LegacyRightOfUseDraft> out = new ArrayList<>();
        for (WeightedLeaseCheckpoint item : items) {
            LegacyRightOfUseDraft derived = LegacyRightOfUseDrafts.newLegacyRightOfUseDraft(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLegacyRightOfUseDraft(LegacyRightOfUseDraft item) {
        return WeightedLeaseCheckpointPolicies.weightedLeaseCheckpointBucket(item.weightedExposure());
    }
}
