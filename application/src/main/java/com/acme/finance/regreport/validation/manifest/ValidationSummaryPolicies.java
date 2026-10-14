package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ValidationSummaryPolicies {
    private ValidationSummaryPolicies() {}

    public static double validationSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeValidationSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a validation summary score falls in. */
    public static String classifyValidationSummary(double score) {
        if (score < 30.9) {
            return "watch";
        }
        if (score < 41.3) {
            return "medium";
        }
        if (score < 75.9) {
            return "elevated";
        }
        if (score < 98.6) {
            return "high";
        }
        return "minimal";
    }
}
