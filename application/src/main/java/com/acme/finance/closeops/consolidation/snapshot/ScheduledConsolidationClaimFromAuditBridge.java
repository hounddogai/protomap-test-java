package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.closeops.elimination.audit.EliminationGroupPolicies;
import com.acme.finance.closeops.elimination.audit.LenientEliminationAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledConsolidationClaimFromAuditBridge {
    private ScheduledConsolidationClaimFromAuditBridge() {}

    public static Map<String, Double> summarizeLenientEliminationAuditsForClaim(List<LenientEliminationAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientEliminationAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledConsolidationClaim> deriveScheduledConsolidationClaimsFromAudit(List<LenientEliminationAudit> items) {
        List<ScheduledConsolidationClaim> out = new ArrayList<>();
        for (LenientEliminationAudit item : items) {
            ScheduledConsolidationClaim derived = ScheduledConsolidationClaims.newScheduledConsolidationClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planScheduledConsolidationClaim(ScheduledConsolidationClaim item) {
        return EliminationGroupPolicies.eliminationGroupWeight(2, true);
    }
}
