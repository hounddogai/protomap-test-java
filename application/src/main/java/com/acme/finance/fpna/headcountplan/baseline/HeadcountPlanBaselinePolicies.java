package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBaselinePolicies {
    private HeadcountPlanBaselinePolicies() {}

    public static List<String> mergeHeadcountPlanBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double headcountPlanBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String headcountPlanBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 27020.0, in order. */
    public static int headcountPlanBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27020.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
