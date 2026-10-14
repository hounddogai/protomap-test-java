package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.closeops.consolidation.bundle.ConsolidationBundlePolicies;
import com.acme.finance.closeops.consolidation.bundle.ConsolidationVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationRuleFromVarianceBridge {
    private EliminationRuleFromVarianceBridge() {}

    public static Map<String, Double> summarizeConsolidationVariancesForRule(List<ConsolidationVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationRule> deriveEliminationRulesFromVariance(List<ConsolidationVariance> items) {
        List<EliminationRule> out = new ArrayList<>();
        for (ConsolidationVariance item : items) {
            EliminationRule derived = EliminationRules.newEliminationRule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeEliminationRule(EliminationRule item) {
        return ConsolidationBundlePolicies.normalizeConsolidationBundleCode(item.getCode());
    }
}
