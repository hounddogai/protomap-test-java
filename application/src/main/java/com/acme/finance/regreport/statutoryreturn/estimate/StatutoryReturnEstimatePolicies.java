package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnEstimatePolicies {
    private StatutoryReturnEstimatePolicies() {}

    /** Names the band a statutory return estimate score falls in. */
    public static String classifyStatutoryReturnEstimate(double score) {
        if (score < 18.3) {
            return "ok";
        }
        if (score < 28.8) {
            return "high";
        }
        if (score < 51.0) {
            return "watch";
        }
        if (score < 97.8) {
            return "medium";
        }
        return "low";
    }

    public static String statutoryReturnEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeStatutoryReturnEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 19448.0, in order. */
    public static int statutoryReturnEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19448.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
