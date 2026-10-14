package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.investor.commitment.digest.CommitmentVariance;
import com.acme.finance.investor.commitment.digest.ManualCommitmentGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackAllocationItemFromVarianceBridge {
    private FallbackAllocationItemFromVarianceBridge() {}

    public static Map<String, Double> summarizeCommitmentVariancesForItem(List<CommitmentVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackAllocationItem> deriveFallbackAllocationItemsFromVariance(List<CommitmentVariance> items) {
        List<FallbackAllocationItem> out = new ArrayList<>();
        for (CommitmentVariance item : items) {
            FallbackAllocationItem derived = FallbackAllocationItems.newFallbackAllocationItem(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateFallbackAllocationItem(FallbackAllocationItem item) {
        return ManualCommitmentGroupPolicies.manualCommitmentGroupWeight(4, true);
    }
}
