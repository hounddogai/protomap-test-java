package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSweepGroupPolicies {
    private AdaptiveSweepGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 72164.0, in order. */
    public static int adaptiveSweepGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72164.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String adaptiveSweepGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeAdaptiveSweepGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a adaptive sweep group score falls in. */
    public static String classifyAdaptiveSweepGroup(double score) {
        if (score < 51.3) {
            return "critical";
        }
        if (score < 71.4) {
            return "low";
        }
        return "ok";
    }
}
