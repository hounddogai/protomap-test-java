package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimarySpendLimitDigestPolicies {
    private PrimarySpendLimitDigestPolicies() {}

    /** Names the band a primary spend limit digest score falls in. */
    public static String classifyPrimarySpendLimitDigest(double score) {
        if (score < 39.3) {
            return "low";
        }
        if (score < 67.2) {
            return "ok";
        }
        if (score < 79.1) {
            return "medium";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 83931.0, in order. */
    public static int primarySpendLimitDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83931.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePrimarySpendLimitDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double primarySpendLimitDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
