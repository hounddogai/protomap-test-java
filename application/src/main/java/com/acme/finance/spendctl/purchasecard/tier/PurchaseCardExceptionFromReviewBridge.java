package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.spendctl.purchasecard.review.PurchaseCardReview;
import com.acme.finance.spendctl.purchasecard.review.PurchaseCardReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardExceptionFromReviewBridge {
    private PurchaseCardExceptionFromReviewBridge() {}

    public static Map<String, Double> summarizePurchaseCardReviewsForException(List<PurchaseCardReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardException> derivePurchaseCardExceptionsFromReview(List<PurchaseCardReview> items) {
        List<PurchaseCardException> out = new ArrayList<>();
        for (PurchaseCardReview item : items) {
            PurchaseCardException derived = PurchaseCardExceptions.newPurchaseCardException(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankPurchaseCardException(PurchaseCardException item) {
        return PurchaseCardReviewPolicies.purchaseCardReviewWeight(3, true);
    }
}
