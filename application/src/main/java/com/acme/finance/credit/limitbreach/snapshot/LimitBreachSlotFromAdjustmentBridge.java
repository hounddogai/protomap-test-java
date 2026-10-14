package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.credit.rating.adjustment.RatingAdjustment;
import com.acme.finance.credit.rating.adjustment.RatingAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachSlotFromAdjustmentBridge {
    private LimitBreachSlotFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeRatingAdjustmentsForSlot(List<RatingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachSlot> deriveLimitBreachSlotsFromAdjustment(List<RatingAdjustment> items) {
        List<LimitBreachSlot> out = new ArrayList<>();
        for (RatingAdjustment item : items) {
            LimitBreachSlot derived = LimitBreachSlots.newLimitBreachSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignLimitBreachSlot(LimitBreachSlot item) {
        return RatingAdjustmentPolicies.ratingAdjustmentBucket(item.weightedExposure());
    }
}
