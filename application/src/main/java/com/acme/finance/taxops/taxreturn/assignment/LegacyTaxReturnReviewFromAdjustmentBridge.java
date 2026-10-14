package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.taxops.taxlot.forecast.ScheduledTaxLotCheckpointPolicies;
import com.acme.finance.taxops.taxlot.forecast.TaxLotAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyTaxReturnReviewFromAdjustmentBridge {
    private LegacyTaxReturnReviewFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeTaxLotAdjustmentsForReview(List<TaxLotAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyTaxReturnReview> deriveLegacyTaxReturnReviewsFromAdjustment(List<TaxLotAdjustment> items) {
        List<LegacyTaxReturnReview> out = new ArrayList<>();
        for (TaxLotAdjustment item : items) {
            LegacyTaxReturnReview derived = LegacyTaxReturnReviews.newLegacyTaxReturnReview(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitLegacyTaxReturnReview(LegacyTaxReturnReview item) {
        return ScheduledTaxLotCheckpointPolicies.scheduledTaxLotCheckpointBucket(item.effectiveVolume());
    }
}
