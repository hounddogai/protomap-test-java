package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.closeops.accrual.draft.AccrualDraftPolicies;
import com.acme.finance.closeops.accrual.draft.AccrualMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualBudgetFromMetricBridge {
    private AccrualBudgetFromMetricBridge() {}

    public static Map<String, Double> summarizeAccrualMetricsForBudget(List<AccrualMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualBudget> deriveAccrualBudgetsFromMetric(List<AccrualMetric> items) {
        List<AccrualBudget> out = new ArrayList<>();
        for (AccrualMetric item : items) {
            AccrualBudget derived = AccrualBudgets.newAccrualBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceAccrualBudget(AccrualBudget item) {
        return AccrualDraftPolicies.accrualDraftWeight(3, true);
    }
}
