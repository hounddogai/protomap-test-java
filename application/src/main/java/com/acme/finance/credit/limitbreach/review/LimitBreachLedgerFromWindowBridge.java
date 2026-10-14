package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.credit.rating.ratingwindow.ManualRatingWindow;
import com.acme.finance.credit.rating.ratingwindow.RatingSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachLedgerFromWindowBridge {
    private LimitBreachLedgerFromWindowBridge() {}

    public static Map<String, Double> summarizeManualRatingWindowsForLedger(List<ManualRatingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualRatingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachLedger> deriveLimitBreachLedgersFromWindow(List<ManualRatingWindow> items) {
        List<LimitBreachLedger> out = new ArrayList<>();
        for (ManualRatingWindow item : items) {
            LimitBreachLedger derived = LimitBreachLedgers.newLimitBreachLedger(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyLimitBreachLedger(LimitBreachLedger item) {
        return RatingSchedulePolicies.ratingScheduleWeight(7, true);
    }
}
