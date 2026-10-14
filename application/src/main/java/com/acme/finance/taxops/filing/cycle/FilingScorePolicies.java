package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingScorePolicies {
    private FilingScorePolicies() {}

    public static String filingScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a filing score code in its canonical FS- form. */
    public static String normalizeFilingScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FS-")) {
            return clean;
        }
        return String.format("FS-%s", clean.replace(" ", "-"));
    }

    public static int filingScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
