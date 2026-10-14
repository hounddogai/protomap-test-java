package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.credit.limitbreach.request.LimitBreachRule;
import com.acme.finance.credit.limitbreach.request.LimitBreachRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCovenantScoreFromRuleBridge {
    private LegacyCovenantScoreFromRuleBridge() {}

    public static Map<String, Double> summarizeLimitBreachRulesForScore(List<LimitBreachRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCovenantScore> deriveLegacyCovenantScoresFromRule(List<LimitBreachRule> items) {
        List<LegacyCovenantScore> out = new ArrayList<>();
        for (LimitBreachRule item : items) {
            LegacyCovenantScore derived = LegacyCovenantScores.newLegacyCovenantScore(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeLegacyCovenantScore(LegacyCovenantScore item) {
        return LimitBreachRulePolicies.limitBreachRuleWeight(8, true);
    }
}
