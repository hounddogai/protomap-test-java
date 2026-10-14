package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.spendctl.approvalchain.window.AdaptiveApprovalChainBudget;
import com.acme.finance.spendctl.approvalchain.window.AdaptiveApprovalChainBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedSpendLimitSlotFromBudgetBridge {
    private BatchedSpendLimitSlotFromBudgetBridge() {}

    public static Map<String, Double> summarizeAdaptiveApprovalChainBudgetsForSlot(List<AdaptiveApprovalChainBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveApprovalChainBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedSpendLimitSlot> deriveBatchedSpendLimitSlotsFromBudget(List<AdaptiveApprovalChainBudget> items) {
        List<BatchedSpendLimitSlot> out = new ArrayList<>();
        for (AdaptiveApprovalChainBudget item : items) {
            BatchedSpendLimitSlot derived = BatchedSpendLimitSlots.newBatchedSpendLimitSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBatchedSpendLimitSlot(BatchedSpendLimitSlot item) {
        return AdaptiveApprovalChainBudgetPolicies.adaptiveApprovalChainBudgetBucket(item.adjustedExposure());
    }
}
