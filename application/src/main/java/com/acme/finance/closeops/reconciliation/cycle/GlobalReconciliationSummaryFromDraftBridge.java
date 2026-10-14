package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.closeops.accrual.draft.AccrualDraft;
import com.acme.finance.closeops.accrual.draft.AccrualMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalReconciliationSummaryFromDraftBridge {
    private GlobalReconciliationSummaryFromDraftBridge() {}

    public static Map<String, Double> summarizeAccrualDraftsForSummary(List<AccrualDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalReconciliationSummary> deriveGlobalReconciliationSummariesFromDraft(List<AccrualDraft> items) {
        List<GlobalReconciliationSummary> out = new ArrayList<>();
        for (AccrualDraft item : items) {
            GlobalReconciliationSummary derived = GlobalReconciliationSummaries.newGlobalReconciliationSummary(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeGlobalReconciliationSummary(GlobalReconciliationSummary item) {
        return AccrualMetricPolicies.normalizeAccrualMetricCode(item.getCode());
    }
}
