package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NavExceptionPolicies {
    private NavExceptionPolicies() {}

    /** Names the band a nav exception score falls in. */
    public static String classifyNavException(double score) {
        if (score < 1.2) {
            return "watch";
        }
        if (score < 3.0) {
            return "critical";
        }
        return "elevated";
    }

    public static int navExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String navExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a nav exception code in its canonical NE- form. */
    public static String normalizeNavExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NE-")) {
            return clean;
        }
        return String.format("NE-%s", clean.replace(" ", "-"));
    }
}
