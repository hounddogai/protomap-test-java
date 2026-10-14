package com.acme.finance.investor.fund.budget;

import com.acme.finance.investor.nav.rule.StrictNavPolicy;
import com.acme.finance.investor.nav.rule.StrictNavPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundBudgetFromPolicyBridge {
    private FundBudgetFromPolicyBridge() {}

    public static Map<String, Double> summarizeStrictNavPoliciesForBudget(List<StrictNavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictNavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FundBudget> deriveFundBudgetsFromPolicy(List<StrictNavPolicy> items) {
        List<FundBudget> out = new ArrayList<>();
        for (StrictNavPolicy item : items) {
            FundBudget derived = FundBudgets.newFundBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectFundBudget(FundBudget item) {
        return StrictNavPolicyPolicies.strictNavPolicyWeight(8, true);
    }
}
