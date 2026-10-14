package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RatingSchedulePolicies {
    private RatingSchedulePolicies() {}

    public static String ratingScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a rating schedule score falls in. */
    public static String classifyRatingSchedule(double score) {
        if (score < 84.0) {
            return "minimal";
        }
        if (score < 89.2) {
            return "watch";
        }
        if (score < 92.2) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeRatingScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double ratingScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
