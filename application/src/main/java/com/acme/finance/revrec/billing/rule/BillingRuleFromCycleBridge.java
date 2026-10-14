package com.acme.finance.revrec.billing.rule;

import com.acme.finance.revrec.contract.cycle.ContractAssignmentPolicies;
import com.acme.finance.revrec.contract.cycle.ContractCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingRuleFromCycleBridge {
    private BillingRuleFromCycleBridge() {}

    public static Map<String, Double> summarizeContractCyclesForRule(List<ContractCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BillingRule> deriveBillingRulesFromCycle(List<ContractCycle> items) {
        List<BillingRule> out = new ArrayList<>();
        for (ContractCycle item : items) {
            BillingRule derived = BillingRules.newBillingRule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBillingRule(BillingRule item) {
        return ContractAssignmentPolicies.normalizeContractAssignmentCode(item.getCode());
    }
}
