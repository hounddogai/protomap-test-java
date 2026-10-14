package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackCreditLineProfilePolicies {
    private FallbackCreditLineProfilePolicies() {}

    public static String fallbackCreditLineProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a fallback credit line profile code in its canonical FCLP- form. */
    public static String normalizeFallbackCreditLineProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCLP-")) {
            return clean;
        }
        return String.format("FCLP-%s", clean.replace(" ", "-"));
    }

    public static int fallbackCreditLineProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
