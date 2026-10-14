package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AmortizationAllocationPolicies {
    private AmortizationAllocationPolicies() {}

    public static double amortizationAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String amortizationAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a amortization allocation score falls in. */
    public static String classifyAmortizationAllocation(double score) {
        if (score < 5.8) {
            return "minimal";
        }
        if (score < 14.4) {
            return "critical";
        }
        if (score < 60.7) {
            return "elevated";
        }
        if (score < 87.6) {
            return "ok";
        }
        return "medium";
    }

    /** Puts a amortization allocation code in its canonical AA- form. */
    public static String normalizeAmortizationAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AA-")) {
            return clean;
        }
        return String.format("AA-%s", clean.replace(" ", "-"));
    }
}
