package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.closeops.reconciliation.cycle.GlobalReconciliationSummary;
import com.acme.finance.closeops.reconciliation.cycle.GlobalReconciliationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalBaselineFromSummaryBridge {
    private JournalBaselineFromSummaryBridge() {}

    public static Map<String, Double> summarizeGlobalReconciliationSummariesForBaseline(List<GlobalReconciliationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalReconciliationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalBaseline> deriveJournalBaselinesFromSummary(List<GlobalReconciliationSummary> items) {
        List<JournalBaseline> out = new ArrayList<>();
        for (GlobalReconciliationSummary item : items) {
            JournalBaseline derived = JournalBaselines.newJournalBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignJournalBaseline(JournalBaseline item) {
        return GlobalReconciliationSummaryPolicies.normalizeGlobalReconciliationSummaryCode(item.getCode());
    }
}
