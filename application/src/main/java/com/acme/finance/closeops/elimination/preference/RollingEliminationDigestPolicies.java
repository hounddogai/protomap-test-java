package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingEliminationDigestPolicies {
    private RollingEliminationDigestPolicies() {}

    public static String rollingEliminationDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a rolling elimination digest code in its canonical RED- form. */
    public static String normalizeRollingEliminationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RED-")) {
            return clean;
        }
        return String.format("RED-%s", clean.replace(" ", "-"));
    }

    public static double rollingEliminationDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
