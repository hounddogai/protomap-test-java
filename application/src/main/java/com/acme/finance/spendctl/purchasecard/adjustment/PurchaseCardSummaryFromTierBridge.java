package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.spendctl.purchasecard.cardtier.FallbackPurchaseCardTier;
import com.acme.finance.spendctl.purchasecard.cardtier.FallbackPurchaseCardTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardSummaryFromTierBridge {
    private PurchaseCardSummaryFromTierBridge() {}

    public static Map<String, Double> summarizeFallbackPurchaseCardTiersForSummary(List<FallbackPurchaseCardTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPurchaseCardTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardSummary> derivePurchaseCardSummariesFromTier(List<FallbackPurchaseCardTier> items) {
        List<PurchaseCardSummary> out = new ArrayList<>();
        for (FallbackPurchaseCardTier item : items) {
            PurchaseCardSummary derived = PurchaseCardSummaries.newPurchaseCardSummary(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyPurchaseCardSummary(PurchaseCardSummary item) {
        return FallbackPurchaseCardTierPolicies.normalizeFallbackPurchaseCardTierCode(item.getCode());
    }
}
