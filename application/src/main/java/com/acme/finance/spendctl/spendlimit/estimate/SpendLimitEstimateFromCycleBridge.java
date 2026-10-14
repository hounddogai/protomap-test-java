package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.spendctl.receipt.draft.ReceiptCycle;
import com.acme.finance.spendctl.receipt.draft.ReceiptProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitEstimateFromCycleBridge {
    private SpendLimitEstimateFromCycleBridge() {}

    public static Map<String, Double> summarizeReceiptCyclesForEstimate(List<ReceiptCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitEstimate> deriveSpendLimitEstimatesFromCycle(List<ReceiptCycle> items) {
        List<SpendLimitEstimate> out = new ArrayList<>();
        for (ReceiptCycle item : items) {
            SpendLimitEstimate derived = SpendLimitEstimates.newSpendLimitEstimate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeSpendLimitEstimate(SpendLimitEstimate item) {
        return ReceiptProfilePolicies.receiptProfileWeight(4, true);
    }
}
