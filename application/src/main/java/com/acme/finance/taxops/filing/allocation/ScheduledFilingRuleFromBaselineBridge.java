package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.taxops.taxreturn.summary.TaxReturnBaseline;
import com.acme.finance.taxops.taxreturn.summary.TaxReturnBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledFilingRuleFromBaselineBridge {
    private ScheduledFilingRuleFromBaselineBridge() {}

    public static Map<String, Double> summarizeTaxReturnBaselinesForRule(List<TaxReturnBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledFilingRule> deriveScheduledFilingRulesFromBaseline(List<TaxReturnBaseline> items) {
        List<ScheduledFilingRule> out = new ArrayList<>();
        for (TaxReturnBaseline item : items) {
            ScheduledFilingRule derived = ScheduledFilingRules.newScheduledFilingRule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveScheduledFilingRule(ScheduledFilingRule item) {
        return TaxReturnBaselinePolicies.taxReturnBaselineBucket(item.projectedLoad());
    }
}
