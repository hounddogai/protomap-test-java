package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.spendctl.receipt.allocation.ReceiptAllocation;
import com.acme.finance.spendctl.receipt.allocation.ReceiptAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptDraftFromAllocationBridge {
    private ReceiptDraftFromAllocationBridge() {}

    public static Map<String, Double> summarizeReceiptAllocationsForDraft(List<ReceiptAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptDraft> deriveReceiptDraftsFromAllocation(List<ReceiptAllocation> items) {
        List<ReceiptDraft> out = new ArrayList<>();
        for (ReceiptAllocation item : items) {
            ReceiptDraft derived = ReceiptDrafts.newReceiptDraft(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignReceiptDraft(ReceiptDraft item) {
        return ReceiptAllocationPolicies.normalizeReceiptAllocationCode(item.getCode());
    }
}
