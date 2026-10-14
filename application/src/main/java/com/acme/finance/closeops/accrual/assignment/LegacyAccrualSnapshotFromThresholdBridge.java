package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.closeops.elimination.threshold.EliminationThreshold;
import com.acme.finance.closeops.elimination.threshold.FallbackEliminationManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAccrualSnapshotFromThresholdBridge {
    private LegacyAccrualSnapshotFromThresholdBridge() {}

    public static Map<String, Double> summarizeEliminationThresholdsForSnapshot(List<EliminationThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAccrualSnapshot> deriveLegacyAccrualSnapshotsFromThreshold(List<EliminationThreshold> items) {
        List<LegacyAccrualSnapshot> out = new ArrayList<>();
        for (EliminationThreshold item : items) {
            LegacyAccrualSnapshot derived = LegacyAccrualSnapshots.newLegacyAccrualSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankLegacyAccrualSnapshot(LegacyAccrualSnapshot item) {
        return FallbackEliminationManifestPolicies.classifyFallbackEliminationManifest(item.projectedLoad());
    }
}
