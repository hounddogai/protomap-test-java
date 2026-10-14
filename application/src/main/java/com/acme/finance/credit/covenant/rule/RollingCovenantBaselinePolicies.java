package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingCovenantBaselinePolicies {
    private RollingCovenantBaselinePolicies() {}

    public static double rollingCovenantBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a rolling covenant baseline score falls in. */
    public static String classifyRollingCovenantBaseline(double score) {
        if (score < 47.3) {
            return "critical";
        }
        if (score < 87.5) {
            return "ok";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 13593.0, in order. */
    public static int rollingCovenantBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13593.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeRollingCovenantBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
