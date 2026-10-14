package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.closeops.reconciliation.metric.ReconciliationMetricPolicies;
import com.acme.finance.closeops.reconciliation.metric.ReconciliationOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationRuleFromOverrideBridge {
    private EliminationRuleFromOverrideBridge() {}

    public static Map<String, Double> summarizeReconciliationOverridesForRule(List<ReconciliationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationRule> deriveEliminationRulesFromOverride(List<ReconciliationOverride> items) {
        List<EliminationRule> out = new ArrayList<>();
        for (ReconciliationOverride item : items) {
            EliminationRule derived = EliminationRules.newEliminationRule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankEliminationRule(EliminationRule item) {
        return ReconciliationMetricPolicies.reconciliationMetricBucket(item.weightedVolume());
    }
}
