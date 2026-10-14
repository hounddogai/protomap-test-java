package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class HeadcountPlanVariancePolicies {
    private HeadcountPlanVariancePolicies() {}

    public static int headcountPlanVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a headcount plan variance code in its canonical HPV- form. */
    public static String normalizeHeadcountPlanVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPV-")) {
            return clean;
        }
        return String.format("HPV-%s", clean.replace(" ", "-"));
    }

    public static double headcountPlanVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String headcountPlanVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
