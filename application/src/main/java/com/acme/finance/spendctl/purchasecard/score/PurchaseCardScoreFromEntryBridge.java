package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.spendctl.vendorspend.budget.VendorSpendEntry;
import com.acme.finance.spendctl.vendorspend.budget.VendorSpendGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardScoreFromEntryBridge {
    private PurchaseCardScoreFromEntryBridge() {}

    public static Map<String, Double> summarizeVendorSpendEntriesForScore(List<VendorSpendEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardScore> derivePurchaseCardScoresFromEntry(List<VendorSpendEntry> items) {
        List<PurchaseCardScore> out = new ArrayList<>();
        for (VendorSpendEntry item : items) {
            PurchaseCardScore derived = PurchaseCardScores.newPurchaseCardScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchPurchaseCardScore(PurchaseCardScore item) {
        return VendorSpendGroupPolicies.normalizeVendorSpendGroupCode(item.getCode());
    }
}
