package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.investor.commitment.window.CommitmentRule;
import com.acme.finance.investor.commitment.window.CommitmentRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallCycleFromRuleBridge {
    private CapitalCallCycleFromRuleBridge() {}

    public static Map<String, Double> summarizeCommitmentRulesForCycle(List<CommitmentRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallCycle> deriveCapitalCallCyclesFromRule(List<CommitmentRule> items) {
        List<CapitalCallCycle> out = new ArrayList<>();
        for (CommitmentRule item : items) {
            CapitalCallCycle derived = CapitalCallCycles.newCapitalCallCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignCapitalCallCycle(CapitalCallCycle item) {
        return CommitmentRulePolicies.classifyCommitmentRule(item.measuredValue());
    }
}
