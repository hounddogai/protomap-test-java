package com.acme.finance.closeops.elimination.window;

import com.acme.finance.closeops.elimination.eliminationledger.EliminationClaim;
import com.acme.finance.closeops.elimination.eliminationledger.EliminationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationSlotFromClaimBridge {
    private EliminationSlotFromClaimBridge() {}

    public static Map<String, Double> summarizeEliminationClaimsForSlot(List<EliminationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationSlot> deriveEliminationSlotsFromClaim(List<EliminationClaim> items) {
        List<EliminationSlot> out = new ArrayList<>();
        for (EliminationClaim item : items) {
            EliminationSlot derived = EliminationSlots.newEliminationSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planEliminationSlot(EliminationSlot item) {
        return EliminationClaimPolicies.eliminationClaimBucket(item.adjustedValue());
    }
}
