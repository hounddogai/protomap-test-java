package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.closeops.consolidation.segment.ConsolidationClaim;
import com.acme.finance.closeops.consolidation.segment.ConsolidationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingEliminationRollupFromClaimBridge {
    private RollingEliminationRollupFromClaimBridge() {}

    public static Map<String, Double> summarizeConsolidationClaimsForRollup(List<ConsolidationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingEliminationRollup> deriveRollingEliminationRollupsFromClaim(List<ConsolidationClaim> items) {
        List<RollingEliminationRollup> out = new ArrayList<>();
        for (ConsolidationClaim item : items) {
            RollingEliminationRollup derived = RollingEliminationRollups.newRollingEliminationRollup(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeRollingEliminationRollup(RollingEliminationRollup item) {
        return ConsolidationClaimPolicies.classifyConsolidationClaim(item.projectedValue());
    }
}
