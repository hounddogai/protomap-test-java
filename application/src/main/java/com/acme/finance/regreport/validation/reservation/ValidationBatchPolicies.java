package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBatchPolicies {
    private ValidationBatchPolicies() {}

    /** Names the band a validation batch score falls in. */
    public static String classifyValidationBatch(double score) {
        if (score < 39.6) {
            return "watch";
        }
        if (score < 79.0) {
            return "elevated";
        }
        return "critical";
    }

    /** Puts a validation batch code in its canonical VB- form. */
    public static String normalizeValidationBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VB-")) {
            return clean;
        }
        return String.format("VB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeValidationBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
