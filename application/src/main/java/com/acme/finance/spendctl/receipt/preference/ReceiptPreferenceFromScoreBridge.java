package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.spendctl.purchasecard.score.LegacyPurchaseCardSlotPolicies;
import com.acme.finance.spendctl.purchasecard.score.PurchaseCardScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptPreferenceFromScoreBridge {
    private ReceiptPreferenceFromScoreBridge() {}

    public static Map<String, Double> summarizePurchaseCardScoresForPreference(List<PurchaseCardScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptPreference> deriveReceiptPreferencesFromScore(List<PurchaseCardScore> items) {
        List<ReceiptPreference> out = new ArrayList<>();
        for (PurchaseCardScore item : items) {
            ReceiptPreference derived = ReceiptPreferences.newReceiptPreference(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreReceiptPreference(ReceiptPreference item) {
        return LegacyPurchaseCardSlotPolicies.legacyPurchaseCardSlotWeight(4, true);
    }
}
