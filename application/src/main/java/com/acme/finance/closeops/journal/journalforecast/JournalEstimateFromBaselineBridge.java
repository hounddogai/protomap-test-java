package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.closeops.reconciliation.reconciliationgroup.ManualReconciliationBaseline;
import com.acme.finance.closeops.reconciliation.reconciliationgroup.TieredReconciliationLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalEstimateFromBaselineBridge {
    private JournalEstimateFromBaselineBridge() {}

    public static Map<String, Double> summarizeManualReconciliationBaselinesForEstimate(List<ManualReconciliationBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualReconciliationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalEstimate> deriveJournalEstimatesFromBaseline(List<ManualReconciliationBaseline> items) {
        List<JournalEstimate> out = new ArrayList<>();
        for (ManualReconciliationBaseline item : items) {
            JournalEstimate derived = JournalEstimates.newJournalEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileJournalEstimate(JournalEstimate item) {
        return TieredReconciliationLedgerPolicies.tieredReconciliationLedgerBucket(item.netExposure());
    }
}
