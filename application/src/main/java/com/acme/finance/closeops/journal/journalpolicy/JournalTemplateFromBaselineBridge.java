package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.closeops.reconciliation.rollup.ReconciliationBaseline;
import com.acme.finance.closeops.reconciliation.rollup.ReconciliationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalTemplateFromBaselineBridge {
    private JournalTemplateFromBaselineBridge() {}

    public static Map<String, Double> summarizeReconciliationBaselinesForTemplate(List<ReconciliationBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalTemplate> deriveJournalTemplatesFromBaseline(List<ReconciliationBaseline> items) {
        List<JournalTemplate> out = new ArrayList<>();
        for (ReconciliationBaseline item : items) {
            JournalTemplate derived = JournalTemplates.newJournalTemplate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectJournalTemplate(JournalTemplate item) {
        return ReconciliationVariancePolicies.classifyReconciliationVariance(item.effectiveTotal());
    }
}
