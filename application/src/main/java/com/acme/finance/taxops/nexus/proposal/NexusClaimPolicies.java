package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NexusClaimPolicies {
    private NexusClaimPolicies() {}

    public static double nexusClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a nexus claim code in its canonical NC- form. */
    public static String normalizeNexusClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NC-")) {
            return clean;
        }
        return String.format("NC-%s", clean.replace(" ", "-"));
    }

    public static String nexusClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
