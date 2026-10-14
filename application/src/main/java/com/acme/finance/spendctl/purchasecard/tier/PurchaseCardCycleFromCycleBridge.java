package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.spendctl.receipt.cycle.DefaultReceiptCycle;
import com.acme.finance.spendctl.receipt.cycle.ReceiptBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardCycleFromCycleBridge {
    private PurchaseCardCycleFromCycleBridge() {}

    public static Map<String, Double> summarizeDefaultReceiptCyclesForCycle(List<DefaultReceiptCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultReceiptCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardCycle> derivePurchaseCardCyclesFromCycle(List<DefaultReceiptCycle> items) {
        List<PurchaseCardCycle> out = new ArrayList<>();
        for (DefaultReceiptCycle item : items) {
            PurchaseCardCycle derived = PurchaseCardCycles.newPurchaseCardCycle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String derivePurchaseCardCycle(PurchaseCardCycle item) {
        return ReceiptBudgetPolicies.receiptBudgetBucket(item.weightedExposure());
    }
}
