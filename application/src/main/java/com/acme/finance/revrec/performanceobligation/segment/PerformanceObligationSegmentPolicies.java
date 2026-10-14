package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationSegmentPolicies {
    private PerformanceObligationSegmentPolicies() {}

    /** Names the band a performance obligation segment score falls in. */
    public static String classifyPerformanceObligationSegment(double score) {
        if (score < 45.5) {
            return "low";
        }
        if (score < 65.6) {
            return "watch";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 78970.0, in order. */
    public static int performanceObligationSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78970.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String performanceObligationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergePerformanceObligationSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
