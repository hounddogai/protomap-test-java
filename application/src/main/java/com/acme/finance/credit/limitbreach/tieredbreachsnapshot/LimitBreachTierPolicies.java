package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachTierPolicies {
    private LimitBreachTierPolicies() {}

    public static double limitBreachTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String limitBreachTierBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a limit breach tier score falls in. */
    public static String classifyLimitBreachTier(double score) {
        if (score < 9.3) {
            return "minimal";
        }
        if (score < 11.6) {
            return "watch";
        }
        if (score < 52.4) {
            return "high";
        }
        if (score < 89.4) {
            return "medium";
        }
        return "low";
    }

    public static List<String> mergeLimitBreachTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
