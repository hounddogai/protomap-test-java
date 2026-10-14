package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.closeops.journal.audit.GlobalJournalGroupPolicies;
import com.acme.finance.closeops.journal.audit.WeightedJournalAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedEliminationCheckpointFromAuditBridge {
    private CappedEliminationCheckpointFromAuditBridge() {}

    public static Map<String, Double> summarizeWeightedJournalAuditsForCheckpoint(List<WeightedJournalAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedJournalAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedEliminationCheckpoint> deriveCappedEliminationCheckpointsFromAudit(List<WeightedJournalAudit> items) {
        List<CappedEliminationCheckpoint> out = new ArrayList<>();
        for (WeightedJournalAudit item : items) {
            CappedEliminationCheckpoint derived = CappedEliminationCheckpoints.newCappedEliminationCheckpoint(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeCappedEliminationCheckpoint(CappedEliminationCheckpoint item) {
        return GlobalJournalGroupPolicies.globalJournalGroupBucket(item.measuredValue());
    }
}
