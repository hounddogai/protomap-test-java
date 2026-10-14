package com.acme.finance.closeops.journal.audit;

import com.acme.finance.closeops.consolidation.plan.ConsolidationPlanPolicies;
import com.acme.finance.closeops.consolidation.plan.PendingConsolidationClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalJournalGroupFromClaimBridge {
    private GlobalJournalGroupFromClaimBridge() {}

    public static Map<String, Double> summarizePendingConsolidationClaimsForGroup(List<PendingConsolidationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingConsolidationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalJournalGroup> deriveGlobalJournalGroupsFromClaim(List<PendingConsolidationClaim> items) {
        List<GlobalJournalGroup> out = new ArrayList<>();
        for (PendingConsolidationClaim item : items) {
            GlobalJournalGroup derived = GlobalJournalGroups.newGlobalJournalGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceGlobalJournalGroup(GlobalJournalGroup item) {
        return ConsolidationPlanPolicies.classifyConsolidationPlan(item.netExposure());
    }
}
