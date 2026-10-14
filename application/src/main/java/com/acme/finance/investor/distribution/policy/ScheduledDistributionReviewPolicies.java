package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledDistributionReviewPolicies {
    private ScheduledDistributionReviewPolicies() {}

    public static List<String> mergeScheduledDistributionReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a scheduled distribution review code in its canonical SDR- form. */
    public static String normalizeScheduledDistributionReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SDR-")) {
            return clean;
        }
        return String.format("SDR-%s", clean.replace(" ", "-"));
    }

    public static String scheduledDistributionReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 23999.0, in order. */
    public static int scheduledDistributionReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23999.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
