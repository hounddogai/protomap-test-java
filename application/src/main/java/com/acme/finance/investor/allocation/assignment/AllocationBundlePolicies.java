package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AllocationBundlePolicies {
    private AllocationBundlePolicies() {}

    /** Puts a allocation bundle code in its canonical AB- form. */
    public static String normalizeAllocationBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AB-")) {
            return clean;
        }
        return String.format("AB-%s", clean.replace(" ", "-"));
    }

    public static String allocationBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double allocationBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
