package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LegacyRightOfUseAssignmentPolicies {
    private LegacyRightOfUseAssignmentPolicies() {}

    /** Puts a legacy right of use assignment code in its canonical LROUA- form. */
    public static String normalizeLegacyRightOfUseAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LROUA-")) {
            return clean;
        }
        return String.format("LROUA-%s", clean.replace(" ", "-"));
    }

    public static String legacyRightOfUseAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double legacyRightOfUseAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
