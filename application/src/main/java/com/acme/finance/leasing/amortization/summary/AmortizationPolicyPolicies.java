package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AmortizationPolicyPolicies {
    private AmortizationPolicyPolicies() {}

    public static double amortizationPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String amortizationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a amortization policy code in its canonical AP- form. */
    public static String normalizeAmortizationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }
}
