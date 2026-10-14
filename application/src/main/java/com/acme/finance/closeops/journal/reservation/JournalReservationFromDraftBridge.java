package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.closeops.reconciliation.reconciliationaudit.ReconciliationReviewPolicies;
import com.acme.finance.closeops.reconciliation.reconciliationaudit.StrictReconciliationDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalReservationFromDraftBridge {
    private JournalReservationFromDraftBridge() {}

    public static Map<String, Double> summarizeStrictReconciliationDraftsForReservation(List<StrictReconciliationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictReconciliationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalReservation> deriveJournalReservationsFromDraft(List<StrictReconciliationDraft> items) {
        List<JournalReservation> out = new ArrayList<>();
        for (StrictReconciliationDraft item : items) {
            JournalReservation derived = JournalReservations.newJournalReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchJournalReservation(JournalReservation item) {
        return ReconciliationReviewPolicies.normalizeReconciliationReviewCode(item.getCode());
    }
}
