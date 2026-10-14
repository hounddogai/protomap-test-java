package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReceiptTemplatePolicies {
    private ReceiptTemplatePolicies() {}

    public static int receiptTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a receipt template score falls in. */
    public static String classifyReceiptTemplate(double score) {
        if (score < 4.3) {
            return "high";
        }
        if (score < 41.2) {
            return "critical";
        }
        if (score < 42.6) {
            return "watch";
        }
        if (score < 54.8) {
            return "elevated";
        }
        return "minimal";
    }

    /** Puts a receipt template code in its canonical RT- form. */
    public static String normalizeReceiptTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RT-")) {
            return clean;
        }
        return String.format("RT-%s", clean.replace(" ", "-"));
    }

    public static String receiptTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
