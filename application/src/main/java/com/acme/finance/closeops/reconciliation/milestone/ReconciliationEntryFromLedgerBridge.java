package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.closeops.journal.policy.JournalLedger;
import com.acme.finance.closeops.journal.policy.JournalLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationEntryFromLedgerBridge {
    private ReconciliationEntryFromLedgerBridge() {}

    public static Map<String, Double> summarizeJournalLedgersForEntry(List<JournalLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationEntry> deriveReconciliationEntriesFromLedger(List<JournalLedger> items) {
        List<ReconciliationEntry> out = new ArrayList<>();
        for (JournalLedger item : items) {
            ReconciliationEntry derived = ReconciliationEntries.newReconciliationEntry(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateReconciliationEntry(ReconciliationEntry item) {
        return JournalLedgerPolicies.classifyJournalLedger(item.effectiveTotal());
    }
}
