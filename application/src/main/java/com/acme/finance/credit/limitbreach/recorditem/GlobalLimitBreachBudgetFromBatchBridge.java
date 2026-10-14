package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.credit.limitbreach.batch.LimitBreachBatch;
import com.acme.finance.credit.limitbreach.batch.RegionalLimitBreachAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalLimitBreachBudgetFromBatchBridge {
    private GlobalLimitBreachBudgetFromBatchBridge() {}

    public static Map<String, Double> summarizeLimitBreachBatchesForBudget(List<LimitBreachBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalLimitBreachBudget> deriveGlobalLimitBreachBudgetsFromBatch(List<LimitBreachBatch> items) {
        List<GlobalLimitBreachBudget> out = new ArrayList<>();
        for (LimitBreachBatch item : items) {
            GlobalLimitBreachBudget derived = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeGlobalLimitBreachBudget(GlobalLimitBreachBudget item) {
        return RegionalLimitBreachAgreementPolicies.normalizeRegionalLimitBreachAgreementCode(item.getCode());
    }
}
