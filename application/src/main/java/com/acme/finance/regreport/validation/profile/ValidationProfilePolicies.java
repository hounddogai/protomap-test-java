package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationProfilePolicies {
    private ValidationProfilePolicies() {}

    public static int validationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a validation profile score falls in. */
    public static String classifyValidationProfile(double score) {
        if (score < 27.5) {
            return "critical";
        }
        if (score < 37.9) {
            return "medium";
        }
        if (score < 38.1) {
            return "minimal";
        }
        if (score < 41.5) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a validation profile code in its canonical VP- form. */
    public static String normalizeValidationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VP-")) {
            return clean;
        }
        return String.format("VP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeValidationProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
