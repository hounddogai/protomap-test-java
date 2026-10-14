package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionTierPolicies {
    private DistributionTierPolicies() {}

    /** Counts how many amounts fit in a budget of 29280.0, in order. */
    public static int distributionTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29280.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String distributionTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeDistributionTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a distribution tier score falls in. */
    public static String classifyDistributionTier(double score) {
        if (score < 71.0) {
            return "watch";
        }
        if (score < 79.6) {
            return "minimal";
        }
        return "critical";
    }
}
