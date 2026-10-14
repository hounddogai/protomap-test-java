package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.closeops.accrual.estimate.AccrualRule;
import com.acme.finance.closeops.accrual.estimate.AccrualRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientPeriodCloseRuleFromRuleBridge {
    private LenientPeriodCloseRuleFromRuleBridge() {}

    public static Map<String, Double> summarizeAccrualRulesForRule(List<AccrualRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientPeriodCloseRule> deriveLenientPeriodCloseRulesFromRule(List<AccrualRule> items) {
        List<LenientPeriodCloseRule> out = new ArrayList<>();
        for (AccrualRule item : items) {
            LenientPeriodCloseRule derived = LenientPeriodCloseRules.newLenientPeriodCloseRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectLenientPeriodCloseRule(LenientPeriodCloseRule item) {
        return AccrualRulePolicies.normalizeAccrualRuleCode(item.getCode());
    }
}
