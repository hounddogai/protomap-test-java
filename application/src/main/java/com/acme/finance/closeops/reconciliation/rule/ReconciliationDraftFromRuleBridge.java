package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.closeops.consolidation.consolidationrule.PrimaryConsolidationDraftPolicies;
import com.acme.finance.closeops.consolidation.consolidationrule.StrictConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationDraftFromRuleBridge {
    private ReconciliationDraftFromRuleBridge() {}

    public static Map<String, Double> summarizeStrictConsolidationRulesForDraft(List<StrictConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationDraft> deriveReconciliationDraftsFromRule(List<StrictConsolidationRule> items) {
        List<ReconciliationDraft> out = new ArrayList<>();
        for (StrictConsolidationRule item : items) {
            ReconciliationDraft derived = ReconciliationDrafts.newReconciliationDraft(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planReconciliationDraft(ReconciliationDraft item) {
        return PrimaryConsolidationDraftPolicies.normalizePrimaryConsolidationDraftCode(item.getCode());
    }
}
