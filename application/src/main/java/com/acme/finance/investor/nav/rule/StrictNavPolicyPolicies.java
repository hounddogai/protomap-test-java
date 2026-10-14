package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictNavPolicyPolicies {
    private StrictNavPolicyPolicies() {}

    public static String strictNavPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a strict nav policy code in its canonical SNP- form. */
    public static String normalizeStrictNavPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SNP-")) {
            return clean;
        }
        return String.format("SNP-%s", clean.replace(" ", "-"));
    }

    public static double strictNavPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int strictNavPolicySpan(int start, int end) {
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
