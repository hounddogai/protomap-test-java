package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.spendctl.purchasecard.snapshot.ScheduledPurchaseCardCheckpointPolicies;
import com.acme.finance.spendctl.purchasecard.snapshot.StrictPurchaseCardSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryReceiptReviewFromScheduleBridge {
    private PrimaryReceiptReviewFromScheduleBridge() {}

    public static Map<String, Double> summarizeStrictPurchaseCardSchedulesForReview(List<StrictPurchaseCardSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictPurchaseCardSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryReceiptReview> derivePrimaryReceiptReviewsFromSchedule(List<StrictPurchaseCardSchedule> items) {
        List<PrimaryReceiptReview> out = new ArrayList<>();
        for (StrictPurchaseCardSchedule item : items) {
            PrimaryReceiptReview derived = PrimaryReceiptReviews.newPrimaryReceiptReview(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePrimaryReceiptReview(PrimaryReceiptReview item) {
        return ScheduledPurchaseCardCheckpointPolicies.normalizeScheduledPurchaseCardCheckpointCode(item.getCode());
    }
}
