package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.spendctl.receipt.rule.ReceiptRule;
import com.acme.finance.spendctl.receipt.rule.ReceiptRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPolicyBreachClaimFromRuleBridge {
    private StrictPolicyBreachClaimFromRuleBridge() {}

    public static Map<String, Double> summarizeReceiptRulesForClaim(List<ReceiptRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPolicyBreachClaim> deriveStrictPolicyBreachClaimsFromRule(List<ReceiptRule> items) {
        List<StrictPolicyBreachClaim> out = new ArrayList<>();
        for (ReceiptRule item : items) {
            StrictPolicyBreachClaim derived = StrictPolicyBreachClaims.newStrictPolicyBreachClaim(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleStrictPolicyBreachClaim(StrictPolicyBreachClaim item) {
        return ReceiptRulePolicies.classifyReceiptRule(item.measuredValue());
    }
}
