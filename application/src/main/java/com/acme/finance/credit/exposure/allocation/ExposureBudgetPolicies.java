package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ExposureBudgetPolicies {
    private ExposureBudgetPolicies() {}

    /** Names the band a exposure budget score falls in. */
    public static String classifyExposureBudget(double score) {
        if (score < 26.7) {
            return "elevated";
        }
        if (score < 57.6) {
            return "watch";
        }
        if (score < 62.0) {
            return "minimal";
        }
        if (score < 73.6) {
            return "critical";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 81509.0, in order. */
    public static int exposureBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81509.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeExposureBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int exposureBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
