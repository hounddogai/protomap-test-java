package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationAllocationPolicies {
    private ValidationAllocationPolicies() {}

    public static double validationAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeValidationAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a validation allocation code in its canonical VA- form. */
    public static String normalizeValidationAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VA-")) {
            return clean;
        }
        return String.format("VA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a validation allocation score falls in. */
    public static String classifyValidationAllocation(double score) {
        if (score < 4.2) {
            return "watch";
        }
        if (score < 40.3) {
            return "minimal";
        }
        return "ok";
    }
}
