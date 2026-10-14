package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.investor.allocation.proposal.AllocationPreference;
import com.acme.finance.investor.allocation.proposal.AllocationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryAllocationAdjustmentFromPreferenceBridge {
    private PrimaryAllocationAdjustmentFromPreferenceBridge() {}

    public static Map<String, Double> summarizeAllocationPreferencesForAdjustment(List<AllocationPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryAllocationAdjustment> derivePrimaryAllocationAdjustmentsFromPreference(List<AllocationPreference> items) {
        List<PrimaryAllocationAdjustment> out = new ArrayList<>();
        for (AllocationPreference item : items) {
            PrimaryAllocationAdjustment derived = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPrimaryAllocationAdjustmentExtra(PrimaryAllocationAdjustment item) {
        return AllocationPreferencePolicies.allocationPreferenceBucket(item.measuredValue());
    }
}
