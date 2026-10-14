package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.closeops.consolidation.rule.ConsolidationMilestonePolicies;
import com.acme.finance.closeops.consolidation.rule.ConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationTemplateFromRuleBridge {
    private ReconciliationTemplateFromRuleBridge() {}

    public static Map<String, Double> summarizeConsolidationRulesForTemplate(List<ConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationTemplate> deriveReconciliationTemplatesFromRule(List<ConsolidationRule> items) {
        List<ReconciliationTemplate> out = new ArrayList<>();
        for (ConsolidationRule item : items) {
            ReconciliationTemplate derived = ReconciliationTemplates.newReconciliationTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveReconciliationTemplate(ReconciliationTemplate item) {
        return ConsolidationMilestonePolicies.classifyConsolidationMilestone(item.effectiveVolume());
    }
}
