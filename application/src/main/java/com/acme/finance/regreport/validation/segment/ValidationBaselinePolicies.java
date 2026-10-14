package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ValidationBaselinePolicies {
    private ValidationBaselinePolicies() {}

    /** Names the band a validation baseline score falls in. */
    public static String classifyValidationBaseline(double score) {
        if (score < 43.2) {
            return "low";
        }
        if (score < 87.8) {
            return "elevated";
        }
        return "medium";
    }

    public static List<String> mergeValidationBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double validationBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int validationBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
