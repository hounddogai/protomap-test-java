package com.acme.finance.investor.fund.budget;

import com.acme.finance.investor.capitalcall.ledger.CapitalCallScorePolicies;
import com.acme.finance.investor.capitalcall.ledger.StrictCapitalCallMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundBudgetFromMappingBridge {
    private FundBudgetFromMappingBridge() {}

    public static Map<String, Double> summarizeStrictCapitalCallMappingsForBudget(List<StrictCapitalCallMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictCapitalCallMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundBudget> deriveFundBudgetsFromMapping(List<StrictCapitalCallMapping> items) {
        List<FundBudget> out = new ArrayList<>();
        for (StrictCapitalCallMapping item : items) {
            FundBudget derived = FundBudgets.newFundBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeFundBudget(FundBudget item) {
        return CapitalCallScorePolicies.capitalCallScoreBucket(item.adjustedTotal());
    }
}
