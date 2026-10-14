package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.revrec.billing.rule.BillingRule;
import com.acme.finance.revrec.billing.rule.BillingRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractBundleFromRuleBridge {
    private ContractBundleFromRuleBridge() {}

    public static Map<String, Double> summarizeBillingRulesForBundle(List<BillingRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ContractBundle> deriveContractBundlesFromRule(List<BillingRule> items) {
        List<ContractBundle> out = new ArrayList<>();
        for (BillingRule item : items) {
            ContractBundle derived = ContractBundles.newContractBundle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleContractBundle(ContractBundle item) {
        return BillingRulePolicies.billingRuleWeight(1, true);
    }
}
