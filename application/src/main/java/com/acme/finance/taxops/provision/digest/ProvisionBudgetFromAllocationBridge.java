package com.acme.finance.taxops.provision.digest;

import com.acme.finance.taxops.filing.allocation.CappedFilingAllocation;
import com.acme.finance.taxops.filing.allocation.ScheduledFilingRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionBudgetFromAllocationBridge {
    private ProvisionBudgetFromAllocationBridge() {}

    public static Map<String, Double> summarizeCappedFilingAllocationsForBudget(List<CappedFilingAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedFilingAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionBudget> deriveProvisionBudgetsFromAllocation(List<CappedFilingAllocation> items) {
        List<ProvisionBudget> out = new ArrayList<>();
        for (CappedFilingAllocation item : items) {
            ProvisionBudget derived = ProvisionBudgets.newProvisionBudget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeProvisionBudget(ProvisionBudget item) {
        return ScheduledFilingRulePolicies.scheduledFilingRuleBucket(item.adjustedExposure());
    }
}
