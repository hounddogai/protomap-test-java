package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultAllocationPolicyPolicies {
    private DefaultAllocationPolicyPolicies() {}

    public static double defaultAllocationPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String defaultAllocationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a default allocation policy code in its canonical DAP- form. */
    public static String normalizeDefaultAllocationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DAP-")) {
            return clean;
        }
        return String.format("DAP-%s", clean.replace(" ", "-"));
    }
}
