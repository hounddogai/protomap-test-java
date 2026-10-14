package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.closeops.consolidation.pendingconsolidationrule.LenientConsolidationRule;
import com.acme.finance.closeops.consolidation.pendingconsolidationrule.LenientConsolidationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationForecastFromRuleBridge {
    private EliminationForecastFromRuleBridge() {}

    public static Map<String, Double> summarizeLenientConsolidationRulesForForecast(List<LenientConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationForecast> deriveEliminationForecastsFromRule(List<LenientConsolidationRule> items) {
        List<EliminationForecast> out = new ArrayList<>();
        for (LenientConsolidationRule item : items) {
            EliminationForecast derived = EliminationForecasts.newEliminationForecast(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeEliminationForecast(EliminationForecast item) {
        return LenientConsolidationRulePolicies.classifyLenientConsolidationRule(item.projectedExposure());
    }
}
