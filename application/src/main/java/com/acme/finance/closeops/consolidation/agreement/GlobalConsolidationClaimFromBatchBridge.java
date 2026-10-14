package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatch;
import com.acme.finance.closeops.periodclose.score.LegacyPeriodCloseBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalConsolidationClaimFromBatchBridge {
    private GlobalConsolidationClaimFromBatchBridge() {}

    public static Map<String, Double> summarizeLegacyPeriodCloseBatchesForClaim(List<LegacyPeriodCloseBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPeriodCloseBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalConsolidationClaim> deriveGlobalConsolidationClaimsFromBatch(List<LegacyPeriodCloseBatch> items) {
        List<GlobalConsolidationClaim> out = new ArrayList<>();
        for (LegacyPeriodCloseBatch item : items) {
            GlobalConsolidationClaim derived = GlobalConsolidationClaims.newGlobalConsolidationClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateGlobalConsolidationClaim(GlobalConsolidationClaim item) {
        return LegacyPeriodCloseBatchPolicies.legacyPeriodCloseBatchWeight(3, true);
    }
}
