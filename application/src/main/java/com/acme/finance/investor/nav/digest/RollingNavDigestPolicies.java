package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingNavDigestPolicies {
    private RollingNavDigestPolicies() {}

    public static String rollingNavDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int rollingNavDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a rolling nav digest code in its canonical RND- form. */
    public static String normalizeRollingNavDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RND-")) {
            return clean;
        }
        return String.format("RND-%s", clean.replace(" ", "-"));
    }
}
