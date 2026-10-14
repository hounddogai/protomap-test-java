package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.spendctl.spendlimit.preference.SpendLimitPreferencePolicies;
import com.acme.finance.spendctl.spendlimit.preference.SpendLimitReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitScheduleFromReviewBridge {
    private SpendLimitScheduleFromReviewBridge() {}

    public static Map<String, Double> summarizeSpendLimitReviewsForSchedule(List<SpendLimitReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitSchedule> deriveSpendLimitSchedulesFromReview(List<SpendLimitReview> items) {
        List<SpendLimitSchedule> out = new ArrayList<>();
        for (SpendLimitReview item : items) {
            SpendLimitSchedule derived = SpendLimitSchedules.newSpendLimitSchedule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitSpendLimitSchedule(SpendLimitSchedule item) {
        return SpendLimitPreferencePolicies.spendLimitPreferenceBucket(item.weightedTotal());
    }
}
