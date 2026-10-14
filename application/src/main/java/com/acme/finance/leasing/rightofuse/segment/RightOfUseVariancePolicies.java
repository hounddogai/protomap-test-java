package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RightOfUseVariancePolicies {
    private RightOfUseVariancePolicies() {}

    /** Puts a right of use variance code in its canonical ROUV- form. */
    public static String normalizeRightOfUseVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUV-")) {
            return clean;
        }
        return String.format("ROUV-%s", clean.replace(" ", "-"));
    }

    public static String rightOfUseVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double rightOfUseVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int rightOfUseVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
