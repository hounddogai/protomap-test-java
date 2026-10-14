package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictDistributionAssignmentPolicies {
    private StrictDistributionAssignmentPolicies() {}

    /** Puts a strict distribution assignment code in its canonical SDA- form. */
    public static String normalizeStrictDistributionAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SDA-")) {
            return clean;
        }
        return String.format("SDA-%s", clean.replace(" ", "-"));
    }

    public static String strictDistributionAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
