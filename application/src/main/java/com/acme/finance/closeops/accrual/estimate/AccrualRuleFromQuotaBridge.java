package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.closeops.accrual.quota.AccrualQuota;
import com.acme.finance.closeops.accrual.quota.PendingAccrualQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualRuleFromQuotaBridge {
    private AccrualRuleFromQuotaBridge() {}

    public static Map<String, Double> summarizeAccrualQuotasForRule(List<AccrualQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualRule> deriveAccrualRulesFromQuota(List<AccrualQuota> items) {
        List<AccrualRule> out = new ArrayList<>();
        for (AccrualQuota item : items) {
            AccrualRule derived = AccrualRules.newAccrualRule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileAccrualRule(AccrualRule item) {
        return PendingAccrualQuotaPolicies.classifyPendingAccrualQuota(item.adjustedLoad());
    }
}
