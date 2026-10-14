package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.spendctl.policybreach.breachwindow.ManualPolicyBreachRule;
import com.acme.finance.spendctl.policybreach.breachwindow.StrictPolicyBreachWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultSpendLimitClaimFromRuleBridge {
    private DefaultSpendLimitClaimFromRuleBridge() {}

    public static Map<String, Double> summarizeManualPolicyBreachRulesForClaim(List<ManualPolicyBreachRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPolicyBreachRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultSpendLimitClaim> deriveDefaultSpendLimitClaimsFromRule(List<ManualPolicyBreachRule> items) {
        List<DefaultSpendLimitClaim> out = new ArrayList<>();
        for (ManualPolicyBreachRule item : items) {
            DefaultSpendLimitClaim derived = DefaultSpendLimitClaims.newDefaultSpendLimitClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyDefaultSpendLimitClaim(DefaultSpendLimitClaim item) {
        return StrictPolicyBreachWindowPolicies.strictPolicyBreachWindowBucket(item.projectedTotal());
    }
}
