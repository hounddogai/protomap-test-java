package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultAmortizationCyclePolicies {
    private DefaultAmortizationCyclePolicies() {}

    public static String defaultAmortizationCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double defaultAmortizationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a default amortization cycle code in its canonical DAC- form. */
    public static String normalizeDefaultAmortizationCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DAC-")) {
            return clean;
        }
        return String.format("DAC-%s", clean.replace(" ", "-"));
    }
}
