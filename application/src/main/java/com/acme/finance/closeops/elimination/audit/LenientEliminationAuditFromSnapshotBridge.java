package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.closeops.periodclose.recorditem.RollingPeriodCloseSnapshot;
import com.acme.finance.closeops.periodclose.recorditem.SeasonalPeriodCloseRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientEliminationAuditFromSnapshotBridge {
    private LenientEliminationAuditFromSnapshotBridge() {}

    public static Map<String, Double> summarizeRollingPeriodCloseSnapshotsForAudit(List<RollingPeriodCloseSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingPeriodCloseSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientEliminationAudit> deriveLenientEliminationAuditsFromSnapshot(List<RollingPeriodCloseSnapshot> items) {
        List<LenientEliminationAudit> out = new ArrayList<>();
        for (RollingPeriodCloseSnapshot item : items) {
            LenientEliminationAudit derived = LenientEliminationAudits.newLenientEliminationAudit(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateLenientEliminationAudit(LenientEliminationAudit item) {
        return SeasonalPeriodCloseRecordPolicies.seasonalPeriodCloseRecordWeight(6, true);
    }
}
