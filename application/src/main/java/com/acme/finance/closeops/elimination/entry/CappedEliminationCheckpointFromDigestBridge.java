package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.closeops.accrual.digest.LenientAccrualDigestPolicies;
import com.acme.finance.closeops.accrual.digest.ScheduledAccrualDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedEliminationCheckpointFromDigestBridge {
    private CappedEliminationCheckpointFromDigestBridge() {}

    public static Map<String, Double> summarizeScheduledAccrualDigestsForCheckpoint(List<ScheduledAccrualDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledAccrualDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedEliminationCheckpoint> deriveCappedEliminationCheckpointsFromDigest(List<ScheduledAccrualDigest> items) {
        List<CappedEliminationCheckpoint> out = new ArrayList<>();
        for (ScheduledAccrualDigest item : items) {
            CappedEliminationCheckpoint derived = CappedEliminationCheckpoints.newCappedEliminationCheckpoint(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCappedEliminationCheckpoint(CappedEliminationCheckpoint item) {
        return LenientAccrualDigestPolicies.normalizeLenientAccrualDigestCode(item.getCode());
    }
}
