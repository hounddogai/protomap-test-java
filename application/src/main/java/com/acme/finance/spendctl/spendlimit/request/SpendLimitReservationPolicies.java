package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitReservationPolicies {
    private SpendLimitReservationPolicies() {}

    public static String spendLimitReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeSpendLimitReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a spend limit reservation score falls in. */
    public static String classifySpendLimitReservation(double score) {
        if (score < 43.8) {
            return "high";
        }
        if (score < 64.9) {
            return "ok";
        }
        if (score < 80.1) {
            return "low";
        }
        if (score < 94.3) {
            return "minimal";
        }
        return "watch";
    }
}
