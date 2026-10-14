package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingTemplatePolicies {
    private FilingTemplatePolicies() {}

    public static int filingTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static double filingTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a filing template code in its canonical FT- form. */
    public static String normalizeFilingTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FT-")) {
            return clean;
        }
        return String.format("FT-%s", clean.replace(" ", "-"));
    }

    public static String filingTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
