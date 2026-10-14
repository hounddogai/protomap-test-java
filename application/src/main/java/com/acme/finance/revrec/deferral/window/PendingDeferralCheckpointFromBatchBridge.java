package com.acme.finance.revrec.deferral.window;

import com.acme.finance.revrec.schedule.schedulebatch.CappedScheduleQuotaPolicies;
import com.acme.finance.revrec.schedule.schedulebatch.FallbackScheduleBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingDeferralCheckpointFromBatchBridge {
    private PendingDeferralCheckpointFromBatchBridge() {}

    public static Map<String, Double> summarizeFallbackScheduleBatchesForCheckpoint(List<FallbackScheduleBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackScheduleBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingDeferralCheckpoint> derivePendingDeferralCheckpointsFromBatch(List<FallbackScheduleBatch> items) {
        List<PendingDeferralCheckpoint> out = new ArrayList<>();
        for (FallbackScheduleBatch item : items) {
            PendingDeferralCheckpoint derived = PendingDeferralCheckpoints.newPendingDeferralCheckpoint(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPendingDeferralCheckpoint(PendingDeferralCheckpoint item) {
        return CappedScheduleQuotaPolicies.normalizeCappedScheduleQuotaCode(item.getCode());
    }
}
