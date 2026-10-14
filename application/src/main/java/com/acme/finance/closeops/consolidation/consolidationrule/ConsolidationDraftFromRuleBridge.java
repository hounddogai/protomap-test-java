package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.closeops.consolidation.rule.BatchedConsolidationTargetPolicies;
import com.acme.finance.closeops.consolidation.rule.ConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationDraftFromRuleBridge {
    private ConsolidationDraftFromRuleBridge() {}

    public static Map<String, Double> summarizeConsolidationRulesForDraft(List<ConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationDraft> deriveConsolidationDraftsFromRule(List<ConsolidationRule> items) {
        List<ConsolidationDraft> out = new ArrayList<>();
        for (ConsolidationRule item : items) {
            ConsolidationDraft derived = ConsolidationDrafts.newConsolidationDraft(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectConsolidationDraft(ConsolidationDraft item) {
        return BatchedConsolidationTargetPolicies.normalizeBatchedConsolidationTargetCode(item.getCode());
    }
}
