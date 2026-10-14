package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.closeops.elimination.variance.BatchedEliminationClaim;
import com.acme.finance.closeops.elimination.variance.PendingEliminationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualJournalAdjustmentFromClaimBridge {
    private ManualJournalAdjustmentFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedEliminationClaimsForAdjustment(List<BatchedEliminationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedEliminationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualJournalAdjustment> deriveManualJournalAdjustmentsFromClaim(List<BatchedEliminationClaim> items) {
        List<ManualJournalAdjustment> out = new ArrayList<>();
        for (BatchedEliminationClaim item : items) {
            ManualJournalAdjustment derived = ManualJournalAdjustments.newManualJournalAdjustment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateManualJournalAdjustment(ManualJournalAdjustment item) {
        return PendingEliminationExceptionPolicies.pendingEliminationExceptionBucket(item.effectiveLoad());
    }
}
