package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.leasing.rightofuse.budget.TieredRightOfUseBudget;
import com.acme.finance.leasing.rightofuse.budget.TieredRightOfUseBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationClaimFromBudgetBridge {
    private AmortizationClaimFromBudgetBridge() {}

    public static Map<String, Double> summarizeTieredRightOfUseBudgetsForClaim(List<TieredRightOfUseBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredRightOfUseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationClaim> deriveAmortizationClaimsFromBudget(List<TieredRightOfUseBudget> items) {
        List<AmortizationClaim> out = new ArrayList<>();
        for (TieredRightOfUseBudget item : items) {
            AmortizationClaim derived = AmortizationClaims.newAmortizationClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAmortizationClaim(AmortizationClaim item) {
        return TieredRightOfUseBudgetPolicies.normalizeTieredRightOfUseBudgetCode(item.getCode());
    }
}
