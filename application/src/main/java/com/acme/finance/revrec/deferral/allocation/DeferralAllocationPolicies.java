package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DeferralAllocationPolicies {
    private DeferralAllocationPolicies() {}

    /** Puts a deferral allocation code in its canonical DA- form. */
    public static String normalizeDeferralAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DA-")) {
            return clean;
        }
        return String.format("DA-%s", clean.replace(" ", "-"));
    }

    public static String deferralAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double deferralAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
