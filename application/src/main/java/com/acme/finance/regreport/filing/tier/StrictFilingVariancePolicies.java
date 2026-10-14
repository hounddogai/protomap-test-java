package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictFilingVariancePolicies {
    private StrictFilingVariancePolicies() {}

    public static int strictFilingVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 93845.0, in order. */
    public static int strictFilingVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93845.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict filing variance score falls in. */
    public static String classifyStrictFilingVariance(double score) {
        if (score < 10.7) {
            return "watch";
        }
        if (score < 15.2) {
            return "high";
        }
        if (score < 28.9) {
            return "critical";
        }
        if (score < 98.6) {
            return "ok";
        }
        return "medium";
    }

    public static List<String> mergeStrictFilingVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
