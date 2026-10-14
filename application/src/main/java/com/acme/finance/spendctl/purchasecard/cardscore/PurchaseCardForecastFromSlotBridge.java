package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.spendctl.purchasecard.policy.ManualPurchaseCardSlot;
import com.acme.finance.spendctl.purchasecard.policy.PendingPurchaseCardPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardForecastFromSlotBridge {
    private PurchaseCardForecastFromSlotBridge() {}

    public static Map<String, Double> summarizeManualPurchaseCardSlotsForForecast(List<ManualPurchaseCardSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPurchaseCardSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardForecast> derivePurchaseCardForecastsFromSlot(List<ManualPurchaseCardSlot> items) {
        List<PurchaseCardForecast> out = new ArrayList<>();
        for (ManualPurchaseCardSlot item : items) {
            PurchaseCardForecast derived = PurchaseCardForecasts.newPurchaseCardForecast(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyPurchaseCardForecast(PurchaseCardForecast item) {
        return PendingPurchaseCardPolicyPolicies.normalizePendingPurchaseCardPolicyCode(item.getCode());
    }
}
