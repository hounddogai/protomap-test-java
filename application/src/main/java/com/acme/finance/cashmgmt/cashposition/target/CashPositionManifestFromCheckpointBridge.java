package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.cashmgmt.cashposition.checkpoint.CashPositionWindowPolicies;
import com.acme.finance.cashmgmt.cashposition.checkpoint.ScheduledCashPositionCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionManifestFromCheckpointBridge {
    private CashPositionManifestFromCheckpointBridge() {}

    public static Map<String, Double> summarizeScheduledCashPositionCheckpointsForManifest(List<ScheduledCashPositionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledCashPositionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionManifest> deriveCashPositionManifestsFromCheckpoint(List<ScheduledCashPositionCheckpoint> items) {
        List<CashPositionManifest> out = new ArrayList<>();
        for (ScheduledCashPositionCheckpoint item : items) {
            CashPositionManifest derived = CashPositionManifests.newCashPositionManifest(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignCashPositionManifest(CashPositionManifest item) {
        return CashPositionWindowPolicies.cashPositionWindowBucket(item.weightedTotal());
    }
}
