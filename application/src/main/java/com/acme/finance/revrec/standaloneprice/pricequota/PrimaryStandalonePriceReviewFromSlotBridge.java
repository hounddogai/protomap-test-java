package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.revrec.standaloneprice.window.AdaptiveStandalonePriceWindowPolicies;
import com.acme.finance.revrec.standaloneprice.window.GlobalStandalonePriceSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryStandalonePriceReviewFromSlotBridge {
    private PrimaryStandalonePriceReviewFromSlotBridge() {}

    public static Map<String, Double> summarizeGlobalStandalonePriceSlotsForReview(List<GlobalStandalonePriceSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalStandalonePriceSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryStandalonePriceReview> derivePrimaryStandalonePriceReviewsFromSlot(List<GlobalStandalonePriceSlot> items) {
        List<PrimaryStandalonePriceReview> out = new ArrayList<>();
        for (GlobalStandalonePriceSlot item : items) {
            PrimaryStandalonePriceReview derived = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balancePrimaryStandalonePriceReview(PrimaryStandalonePriceReview item) {
        return AdaptiveStandalonePriceWindowPolicies.adaptiveStandalonePriceWindowBucket(item.netExposure());
    }
}
