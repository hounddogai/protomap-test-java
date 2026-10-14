package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.spendctl.receipt.cycle.DefaultReceiptCycle;
import com.acme.finance.spendctl.receipt.cycle.ReceiptBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptAssignmentFromCycleBridge {
    private ReceiptAssignmentFromCycleBridge() {}

    public static Map<String, Double> summarizeDefaultReceiptCyclesForAssignment(List<DefaultReceiptCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultReceiptCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptAssignment> deriveReceiptAssignmentsFromCycle(List<DefaultReceiptCycle> items) {
        List<ReceiptAssignment> out = new ArrayList<>();
        for (DefaultReceiptCycle item : items) {
            ReceiptAssignment derived = ReceiptAssignments.newReceiptAssignment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreReceiptAssignment(ReceiptAssignment item) {
        return ReceiptBudgetPolicies.receiptBudgetBucket(item.effectiveExposure());
    }
}
