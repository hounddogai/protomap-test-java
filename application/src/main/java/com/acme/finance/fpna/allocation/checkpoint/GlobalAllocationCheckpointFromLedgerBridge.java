package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.fpna.headcountplan.defaultplanledger.FallbackHeadcountPlanAdjustmentPolicies;
import com.acme.finance.fpna.headcountplan.defaultplanledger.LegacyHeadcountPlanLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalAllocationCheckpointFromLedgerBridge {
    private GlobalAllocationCheckpointFromLedgerBridge() {}

    public static Map<String, Double> summarizeLegacyHeadcountPlanLedgersForCheckpoint(List<LegacyHeadcountPlanLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyHeadcountPlanLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalAllocationCheckpoint> deriveGlobalAllocationCheckpointsFromLedger(List<LegacyHeadcountPlanLedger> items) {
        List<GlobalAllocationCheckpoint> out = new ArrayList<>();
        for (LegacyHeadcountPlanLedger item : items) {
            GlobalAllocationCheckpoint derived = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeGlobalAllocationCheckpoint(GlobalAllocationCheckpoint item) {
        return FallbackHeadcountPlanAdjustmentPolicies.normalizeFallbackHeadcountPlanAdjustmentCode(item.getCode());
    }
}
