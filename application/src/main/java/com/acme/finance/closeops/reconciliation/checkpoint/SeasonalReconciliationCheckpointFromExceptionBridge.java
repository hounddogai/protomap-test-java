package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.closeops.reconciliation.metric.ReconciliationException;
import com.acme.finance.closeops.reconciliation.metric.ReconciliationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalReconciliationCheckpointFromExceptionBridge {
    private SeasonalReconciliationCheckpointFromExceptionBridge() {}

    public static Map<String, Double> summarizeReconciliationExceptionsForCheckpoint(List<ReconciliationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalReconciliationCheckpoint> deriveSeasonalReconciliationCheckpointsFromException(List<ReconciliationException> items) {
        List<SeasonalReconciliationCheckpoint> out = new ArrayList<>();
        for (ReconciliationException item : items) {
            SeasonalReconciliationCheckpoint derived = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankSeasonalReconciliationCheckpoint(SeasonalReconciliationCheckpoint item) {
        return ReconciliationExceptionPolicies.reconciliationExceptionBucket(item.weightedTotal());
    }
}
