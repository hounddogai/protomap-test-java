package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedTemplateDigestPolicies {
    private WeightedTemplateDigestPolicies() {}

    public static int weightedTemplateDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a weighted template digest code in its canonical WTD- form. */
    public static String normalizeWeightedTemplateDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WTD-")) {
            return clean;
        }
        return String.format("WTD-%s", clean.replace(" ", "-"));
    }

    public static String weightedTemplateDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
