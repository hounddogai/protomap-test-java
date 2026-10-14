package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingFilingVariancePolicies {
    private RollingFilingVariancePolicies() {}

    public static double rollingFilingVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRollingFilingVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a rolling filing variance score falls in. */
    public static String classifyRollingFilingVariance(double score) {
        if (score < 5.3) {
            return "medium";
        }
        if (score < 62.7) {
            return "elevated";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 36093.0, in order. */
    public static int rollingFilingVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36093.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
