package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictDriverWindowPolicies {
    private StrictDriverWindowPolicies() {}

    public static int strictDriverWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a strict driver window code in its canonical SDW- form. */
    public static String normalizeStrictDriverWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SDW-")) {
            return clean;
        }
        return String.format("SDW-%s", clean.replace(" ", "-"));
    }

    public static String strictDriverWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
