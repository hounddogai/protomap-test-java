package com.acme.finance.regreport.filing.rule;

import com.acme.finance.regreport.statutoryreturn.metric.StatutoryReturnSlot;
import com.acme.finance.regreport.statutoryreturn.metric.StatutoryReturnVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingRuleFromSlotBridge {
    private FilingRuleFromSlotBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnSlotsForRule(List<StatutoryReturnSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingRule> deriveFilingRulesFromSlot(List<StatutoryReturnSlot> items) {
        List<FilingRule> out = new ArrayList<>();
        for (StatutoryReturnSlot item : items) {
            FilingRule derived = FilingRules.newFilingRule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyFilingRule(FilingRule item) {
        return StatutoryReturnVariancePolicies.normalizeStatutoryReturnVarianceCode(item.getCode());
    }
}
