package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CovenantBatchPolicies {
    private CovenantBatchPolicies() {}

    public static List<String> mergeCovenantBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String covenantBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double covenantBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a covenant batch score falls in. */
    public static String classifyCovenantBatch(double score) {
        if (score < 4.5) {
            return "low";
        }
        if (score < 21.9) {
            return "elevated";
        }
        if (score < 62.5) {
            return "watch";
        }
        if (score < 96.0) {
            return "minimal";
        }
        return "medium";
    }
}
