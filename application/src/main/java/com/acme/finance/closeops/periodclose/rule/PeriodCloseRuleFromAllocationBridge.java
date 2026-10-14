package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.closeops.journal.mapping.CappedJournalAllocation;
import com.acme.finance.closeops.journal.mapping.JournalBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseRuleFromAllocationBridge {
    private PeriodCloseRuleFromAllocationBridge() {}

    public static Map<String, Double> summarizeCappedJournalAllocationsForRule(List<CappedJournalAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedJournalAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseRule> derivePeriodCloseRulesFromAllocation(List<CappedJournalAllocation> items) {
        List<PeriodCloseRule> out = new ArrayList<>();
        for (CappedJournalAllocation item : items) {
            PeriodCloseRule derived = PeriodCloseRules.newPeriodCloseRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planPeriodCloseRule(PeriodCloseRule item) {
        return JournalBundlePolicies.normalizeJournalBundleCode(item.getCode());
    }
}
