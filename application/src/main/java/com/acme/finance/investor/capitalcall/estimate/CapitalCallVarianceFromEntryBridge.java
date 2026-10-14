package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.investor.allocation.entry.AllocationEntry;
import com.acme.finance.investor.allocation.entry.WeightedAllocationEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallVarianceFromEntryBridge {
    private CapitalCallVarianceFromEntryBridge() {}

    public static Map<String, Double> summarizeAllocationEntriesForVariance(List<AllocationEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallVariance> deriveCapitalCallVariancesFromEntry(List<AllocationEntry> items) {
        List<CapitalCallVariance> out = new ArrayList<>();
        for (AllocationEntry item : items) {
            CapitalCallVariance derived = CapitalCallVariances.newCapitalCallVariance(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeCapitalCallVariance(CapitalCallVariance item) {
        return WeightedAllocationEntryPolicies.normalizeWeightedAllocationEntryCode(item.getCode());
    }
}
